package com.po.auth.filter;

import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.constant.auth.AuthorityTypeEnum;
import com.po.context.web.filter.AbstractWhiteListPathFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.expression.AccessException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.AntPathMatcher;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.util.Collection;

public class AuthorizationPathFilter extends AbstractWhiteListPathFilter {

    private final AuthorityTypeEnum authorityTypeEnum;

    /**
     * AntPathMatcher对象，用于匹配URL模式。
     */
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    public AuthorizationPathFilter(AuthorityTypeEnum authorityTypeEnum, JWTProperties jwtProperties, SecurityProperties securityProperties) {
        super(jwtProperties, securityProperties);
        this.authorityTypeEnum = authorityTypeEnum;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
        String uri = request.getRequestURI();
        boolean whiteUri = isWhiteUri(uri);
        if(authorityTypeEnum != AuthorityTypeEnum.AUTHORITY_PATH || whiteUri) { //是否启动路径校验
            chain.doFilter(request, response);
            return;
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        boolean match = false;
        for (GrantedAuthority authority : authorities) {
            String path = authority.getAuthority();
            if(antPathMatcher.match(path, uri)) {
                match = true;
                break;
            }
        }
        //没有对应的访问权限
        if(!match) throw new RRException(ResultEnum.PERMISSION_DENIED_ERROR);
        chain.doFilter(request, response);
    }
}
