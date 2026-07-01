package com.po.auth.strategy.login;

import cn.hutool.core.util.StrUtil;
import com.po.auth.cache.AuthCache;
import com.po.auth.cache.LoginDeviceCache;
import com.po.auth.cache.SysUserCache;
import com.po.auth.cache.TokenCache;
import com.po.auth.domain.entity.SysUser;
import com.po.context.constant.auth.LoginDeviceEnum;
import com.po.auth.event.UpdateLoginUserAddressInfoEvent;
import com.po.auth.repository.SysUserRepository;
import com.po.auth.utils.CacheKeyUtil;
import com.po.auth.utils.JWTUtil;
import com.po.context.auth.IdentifyMember;
import com.po.context.auth.constant.LoginMethodEnum;
import com.po.context.auth.login.form.LoginFormDTO;
import com.po.context.auth.login.form.LoginOutFormDTO;
import com.po.context.common.listen.TokenEventCenter;
import com.po.context.common.utils.AssertUtil;
import com.po.context.common.utils.ServletUtil;
import com.po.context.common.utils.SpringContextProvider;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.constant.CharacterConstants;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.poi.util.StringUtil;

import java.util.Objects;
import java.util.Optional;

/**
 * 抽象登录策略类，实现了登录策略接口。
 *
 * <p>该类提供了登录策略的通用实现，包括参数校验、验证码校验、令牌创建和登录信息更新等功能。</p>
 *
 * <p>具体的登录策略实现类可以继承该抽象类，重写execute方法来实现特定的登录逻辑。</p>
 */
public abstract class LoginAbstractStrategy implements LoginStrategy {

    /**
     * 令牌缓存，用于存储和管理用户的登录令牌。
     */
    private TokenCache tokenCache;

    /**
     * JWT属性配置，用于配置JWT令牌的生成和解析。
     */
    private JWTProperties jwtProperties;

    /**
     * 登录设备缓存，用于存储用户登录设备的相关信息。
     */
    private LoginDeviceCache loginDeviceCache;

    /**
     * 系统用户缓存，用于存储和管理用户信息。
     */
    private SysUserCache sysUserCache;

    /**
     * 认证用户缓存，用于各个模块交互使用
     */
    private AuthCache authCache;


    private SysUserRepository sysUserRepository;


    public LoginAbstractStrategy(TokenCache tokenCache, JWTProperties jwtProperties, LoginDeviceCache loginDeviceCache, SysUserCache sysUserCache, AuthCache authCache, SysUserRepository sysUserRepository) {
        this.tokenCache = tokenCache;
        this.jwtProperties = jwtProperties;
        this.loginDeviceCache = loginDeviceCache;
        this.sysUserCache = sysUserCache;
        this.authCache = authCache;
        this.sysUserRepository = sysUserRepository;
    }

    /**
     * 校验登录参数。
     *
     * <p>该方法根据登录方式对登录参数进行校验。</p>
     *
     * @param loginParamDTO 登录参数数据传输对象。
     */
    protected void checkParam(LoginFormDTO loginParamDTO) {
        LoginMethodEnum loginMethodEnum = LoginMethodEnum.get(loginParamDTO.getLoginMethod());
        AssertUtil.validateEntity(loginParamDTO, true, loginMethodEnum.getGrouptClass());
    }

    /**
     * 构建设备缓存key。
     *
     * <p>该方法根据用户ID和设备信息构建设备缓存的key。</p>
     *
     * @param userId 用户ID。
     * @param device 设备信息。
     * @return 设备缓存key。
     */
  /*  public String buildDeviceCacheKey(Long userId, String device) {
        return userId + CharacterConstants.COLON + device;
    }*/


    /**
     * 创建令牌。
     *
     * <p>该方法根据用户ID、设备信息和JWT属性配置创建JWT令牌。</p>
     *
     * @param identifyMember 用户
     * @param model 登录参数模型。
     * @return 创建的JWT令牌。
     */
    protected String createToken(IdentifyMember identifyMember, LoginFormDTO model) {
        // 判断设备是否为空
        Long userId = identifyMember.idAsLong();
        String deviceKey = CacheKeyUtil.buildDeviceCacheKey(userId, model.getDevice());
        boolean force = model.isForce();
        // 根据用户id和设备查询token
        String oldToken = Optional.ofNullable(loginDeviceCache).flatMap(cache->Optional.ofNullable(loginDeviceCache.get(deviceKey))).orElse(CharacterConstants.EMPTY);
        // 判断是否开启并发登录,存在token,那么将以前的token去掉
        if (StrUtil.isNotBlank(oldToken) && !jwtProperties.getOpenConcurrent() && force) {
            tokenCache.delete(oldToken); //删除旧的token
            loginDeviceCache.delete(deviceKey);
        }

        // 创建token
        String token = JWTUtil.createToken(userId, model.getDevice(), jwtProperties.getTimeout(), model.getOther());
        if(Objects.nonNull(tokenCache) && Objects.nonNull(loginDeviceCache)){
            tokenCache.set(deviceKey,token);
            loginDeviceCache.set(deviceKey, token);
        }
        // 发布事件
        SysUser sysUser = Optional.ofNullable(sysUserCache).flatMap(cache -> Optional.ofNullable(sysUserCache.get(userId))).orElseGet(() -> sysUserRepository.getById(userId));
        TokenEventCenter.doLogin(userId, token, sysUser.getUsername());
        if(Objects.nonNull(sysUserCache) && Objects.nonNull(authCache)){
            authCache.set(token,sysUser);
            sysUserCache.set(userId,sysUser);
        }
        return token;
    }


    protected boolean haveOldToken(Long userId, String device) {
        String deviceKey = CacheKeyUtil.buildDeviceCacheKey(userId, device);
        // 根据用户id和设备查询token
        String oldToken = Optional.ofNullable(loginDeviceCache).flatMap(cache->Optional.ofNullable(loginDeviceCache.get(deviceKey))).orElse(CharacterConstants.EMPTY);
        return StringUtil.isNotBlank(oldToken);
    }


    @Override
    public boolean logout(LoginOutFormDTO loginOutFormDTO) {
        if (StrUtil.isBlank(loginOutFormDTO.getDevice()) || StrUtil.isEmpty(loginOutFormDTO.getLoginMethod())) {
            loginOutFormDTO.setDevice(LoginDeviceEnum.DEFAULT.getType());
        }
        String token = loginOutFormDTO.getToken();
        Long loginId = JWTUtil.getLoginId(token);
        String key = CacheKeyUtil.buildDeviceCacheKey(loginId, loginOutFormDTO.getDevice());
        tokenCache.delete(token);
        authCache.delete(token);
        loginDeviceCache.delete(key);
        sysUserCache.delete(loginId);
        return true;
    }

    /**
     * 更新登录用户的地址信息。
     *
     * <p>该方法发布更新登录信息事件。</p>
     *
     * @param sysUser 用户。
     */
    protected void updateLoginUserAddressInfo(SysUser sysUser){
        HttpServletRequest request = ServletUtil.getRequest();
        UpdateLoginUserAddressInfoEvent event = new UpdateLoginUserAddressInfoEvent(sysUser,request);
        SpringContextProvider.context().publishEvent(event);
    }


}