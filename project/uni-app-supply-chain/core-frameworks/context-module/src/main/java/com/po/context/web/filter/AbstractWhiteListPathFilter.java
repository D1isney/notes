package com.po.context.web.filter;

import cn.hutool.core.collection.CollUtil;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.config.properties.auth.SecurityProperties;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractWhiteListPathFilter extends OncePerRequestFilter {

    /**
     * JWT属性配置，用于获取JWT相关配置信息。
     */
    private final JWTProperties jwtProperties;
    /**
     * 安全属性配置，用于获取安全相关配置信息。
     */
    private final SecurityProperties securityProperties;
    /**
     * AntPathMatcher对象，用于匹配URL模式。
     */
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    public AbstractWhiteListPathFilter(JWTProperties jwtProperties, SecurityProperties securityProperties) {
        this.jwtProperties = jwtProperties;
        this.securityProperties = securityProperties;
    }

    /**
     * 是否为白名单的uri
     * @param uri
     * @return
     */
    protected boolean isWhiteUri(String uri) {
        boolean isIgnored = false;
        List<String> jwtPropertiesIgnoreUrls = jwtProperties.getIgnoreUrls();
        List<String> securityPropertiesIgnoreUrls = securityProperties.getIgnoreUrls();

        List<String> ignoreUrls = new ArrayList<>(jwtPropertiesIgnoreUrls.size() + securityPropertiesIgnoreUrls.size());
        if(!CollUtil.isEmpty(jwtPropertiesIgnoreUrls)){
            ignoreUrls.addAll(jwtPropertiesIgnoreUrls);
        }
        if(!CollUtil.isEmpty(securityPropertiesIgnoreUrls)){
            ignoreUrls.addAll(securityPropertiesIgnoreUrls);
        }
        if(!CollUtil.isEmpty(ignoreUrls)){
            for (String pattern : ignoreUrls) {
                if (antPathMatcher.match(pattern, uri)) {
                    isIgnored = true;
                    break;
                }
            }
        }
        return isIgnored;
    }


}
