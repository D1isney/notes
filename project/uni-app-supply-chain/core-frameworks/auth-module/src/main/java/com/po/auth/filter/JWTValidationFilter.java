package com.po.auth.filter;

import cn.hutool.core.util.StrUtil;
import com.po.auth.cache.SysUserCache;
import com.po.auth.cache.SysUserMenuCache;
import com.po.auth.cache.SysUserRoleCache;
import com.po.auth.cache.TokenCache;
import com.po.auth.constant.JWTConstant;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.handler.CustomAuthenticationHandler;
import com.po.auth.utils.CacheKeyUtil;
import com.po.auth.utils.JWTUtil;
import com.po.auth.utils.SecurityUtil;
import com.po.context.auth.IdentifyRepository;
import com.po.context.common.enums.CommonEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.common.utils.ResponseUtil;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.constant.auth.AuthorityTypeEnum;
import com.po.context.constant.auth.LoginErrorEnum;
import com.po.context.constant.auth.TokenErrorEnum;
import com.po.context.constant.auth.TokenStatusEnum;
import com.po.context.web.filter.AbstractWhiteListPathFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.AntPathMatcher;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * JWT Token校验过滤器，用于Spring Security安全框架。
 *
 * <p>该过滤器负责从请求中获取JWT Token，并校验其合法性。如果Token合法，则将Authentication设置到Spring Security上下文中；
 * 如果Token不合法，则清空Spring Security上下文，并返回相应的响应。</p>
 *
 * <p>过滤器会检查请求的URL是否在忽略Token校验的列表中，如果不在列表中，则进行Token校验。</p>
 *
 * <p>校验流程包括：检查Token是否存在、是否包含前缀、是否有效、Token状态是否正常、用户是否存在以及用户权限是否有效。</p>
 *
 * <p>如果Token校验过程中出现异常，会清空Spring Security上下文，并返回相应的错误响应。</p>
 *
 */
public class JWTValidationFilter extends AbstractWhiteListPathFilter {

    /**
     * JWT属性配置，用于获取JWT相关配置信息。
     */
    private final JWTProperties jwtProperties;
    /**
     * 安全属性配置，用于获取安全相关配置信息。
     */
    private final SecurityProperties securityProperties;
    /**
     * Token缓存，用于存储和查找Token信息。
     */
    private final TokenCache tokenCache;
    /**
     * 系统用户缓存，用于获取用户信息。
     */
    private final SysUserCache sysUserCache;
    /**
     * 自定义认证处理器，用于处理认证相关操作。
     */
    private final CustomAuthenticationHandler customizationHandler;
    /**
     * 用户菜单缓存，用于获取用户菜单权限。
     */
    private final SysUserMenuCache sysUserMenuCache;
    /**
     * 用户角色缓存，用于获取用户角色信息。
     */
    private final SysUserRoleCache sysUserRoleCache;

    /**
     * AntPathMatcher对象，用于匹配URL模式。
     */
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();
    /**
     * Logger对象，用于记录日志信息。
     */
    private final Logger log = LoggerFactory.getLogger(JWTValidationFilter.class);

    private final IdentifyRepository identifyRepository;


    public JWTValidationFilter(JWTProperties jwtProperties, SecurityProperties securityProperties, TokenCache tokenCache,
                               SysUserCache sysUserCache, CustomAuthenticationHandler customizationHandler, SysUserMenuCache sysUserMenuCache,
                               SysUserRoleCache sysUserRoleCache,IdentifyRepository identifyRepository) {
        super(jwtProperties, securityProperties);
        this.jwtProperties = jwtProperties;
        this.securityProperties = securityProperties;
        this.tokenCache = tokenCache;
        this.sysUserCache = sysUserCache;
        this.customizationHandler = customizationHandler;
        this.sysUserMenuCache = sysUserMenuCache;
        this.sysUserRoleCache = sysUserRoleCache;
        this.identifyRepository = identifyRepository;
    }

    /**
     * 从请求中获取JWT Token，校验JWT Token是否合法。
     *
     * <p>如果合法则将Authentication设置到Spring Security Context上下文中；
     * 如果不合法则清空Spring Security Context上下文，并直接返回响应。</p>
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String language = request.getHeader(jwtProperties.getLanguage());
        identifyRepository.setLanguage(language);
        String uri = request.getRequestURI();
        boolean whiteUri = isWhiteUri(uri);
        // 检查是否需要忽略token校验
        if (securityProperties.isEnableGlobalInterceptor() && !whiteUri) {
            // 如果URL不在忽略列表中，则进行token校验
            validateToken(request, response);
        }
        // Token有效或无Token时继续执行过滤链
        try {
            filterChain.doFilter(request, response);
        }finally {
            identifyRepository.removeCurContext();
        }

    }

    /**
     * 校验Token是否有效。
     */
    private void validateToken(HttpServletRequest request, HttpServletResponse response) {
        String token = request.getHeader(jwtProperties.getHeader());

        try {
            // 判断Token是否存在
            AssertUtil.isNull(token, TokenErrorEnum.NOT_TOKEN);
            // 判断是否包含前缀
            if (StrUtil.isNotEmpty(jwtProperties.getPrefix())) {
                AssertUtil.checkNotStartWith(token, jwtProperties.getPrefix(), TokenErrorEnum.TOKEN_NOT_TAKE_PREFIX_ERROR);
                // 保留截取prefix后的token
                token = token.substring(jwtProperties.getPrefix().length() + JWTConstant.TOKEN_CONNECTOR_CHAT.length());
            }
            String key = CacheKeyUtil.buildDeviceCacheKey(JWTUtil.getLoginId(token), JWTUtil.getDevice(token));
            //解析token
            if(!jwtProperties.getOpenConcurrent()){ //是否只允许一个用户登录
                // 判断Token是否有效
                AssertUtil.isFalse(tokenCache.exist(key), TokenErrorEnum.TOKEN_TIMEOUT);
            }
            // 解析Token的用户id
            Long userId = SecurityUtil.getLoginIdAsLong();
            SysUser sysUser = sysUserCache.get(userId);
            AssertUtil.isNull(identifyRepository.getByIdentify(userId), LoginErrorEnum.ACCOUNT_NOT_EXIST_ERROR);
            // 获取用户所拥有的权限
            List<SimpleGrantedAuthority> authorityList = new ArrayList<>();
            if (Objects.equals(AuthorityTypeEnum.ROLE, securityProperties.getAuthorityType())) {
                List<SysRole> sysRoles = sysUserRoleCache.getRoleListByUserId(userId);
                authorityList = sysRoles.stream()
                        .map(role -> new SimpleGrantedAuthority( role.getRoleKey()))
                        .toList();
            } else if (Objects.equals(AuthorityTypeEnum.AUTHORITY, securityProperties.getAuthorityType()) || Objects.equals(AuthorityTypeEnum.AUTHORITY_PATH, securityProperties.getAuthorityType()) ) {
                List<SysMenu> sysMenus = sysUserMenuCache.getMenuListByUserId(userId);
                authorityList = sysMenus.stream()
                        .map(menu -> new SimpleGrantedAuthority(Objects.equals(AuthorityTypeEnum.AUTHORITY, securityProperties.getAuthorityType()) ? menu.getMenuPermission() : menu.getPath()))
                        .toList();
            }
            sysUser.setAuthorities(authorityList);
            // 封装用户信息
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(sysUser, null, sysUser.getAuthorities());
            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            // 设置到spring security上下文
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            identifyRepository.setCurContext(sysUser,token);
        } catch (Exception e) {
            SecurityContextHolder.clearContext();
            if (e instanceof AuthenticationException) {
                customizationHandler.commence(request, response, (AuthenticationException) e);
            } else if (e instanceof RRException) {
                ResponseUtil.writeErrMsg(response, (RRException) e);
            } else {
                log.error("token校验过程出现异常:{}", e.getMessage());
                e.printStackTrace();
                ResponseUtil.writeErrMsg(response, TokenErrorEnum.TOKEN_PARSE_ERROR);
            }
        }
    }

    /**
     * 检查给定的状态码是否属于预定义的token错误代码，并抛出相应的异常。
     *
     * @param tokenStatusEnum 要检查的枚举
     * @param response HttpServletResponse对象，用于返回错误信息
     */
    public void checkTokenErrorCode(TokenStatusEnum tokenStatusEnum, HttpServletResponse response) {
        CommonEnum commonEnum = switch (tokenStatusEnum) {
            case INVALID_TOKEN -> TokenErrorEnum.INVALID_TOKEN;
            case TOKEN_TIMEOUT -> TokenErrorEnum.TOKEN_TIMEOUT;
            case BE_REPLACED -> TokenErrorEnum.BE_REPLACED;
            case KICK_OUT -> TokenErrorEnum.KICK_OUT;
            case DISABLE -> TokenErrorEnum.DISABLE;
            case TOKEN_ERROR -> TokenErrorEnum.TOKEN_ERROR;
            case TOKEN_PARSE_ERROR -> TokenErrorEnum.TOKEN_PARSE_ERROR;
            case INVALID_KEY_ERROR -> TokenErrorEnum.INVALID_KEY_ERROR;
            case TOKEN_NOT_TAKE_PREFIX_ERROR -> TokenErrorEnum.TOKEN_NOT_TAKE_PREFIX_ERROR;
        };
        ResponseUtil.writeErrMsg(response, commonEnum);
    }
}