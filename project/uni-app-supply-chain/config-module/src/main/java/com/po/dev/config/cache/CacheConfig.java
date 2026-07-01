package com.po.dev.config.cache;

import com.po.auth.cache.*;
import com.po.auth.cache.AuthCache;
import com.po.auth.repository.SysMenuRepository;
import com.po.auth.repository.SysRoleRepository;
import com.po.auth.repository.SysUserRepository;
import com.po.cache.disable.CaffeineDisableStorage;
import com.po.cache.disable.DisableFactory;
import com.po.cache.disable.RedisDisableStorage;
import com.po.context.cache.disable.DisableStorage;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.config.properties.cache.CacheProperties;
import com.po.context.constant.cache.CacheStrategyEnum;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Configuration
@ConditionalOnBean(CacheConfigEnable.class)
public class CacheConfig {



    @Bean
    @ConditionalOnMissingBean(DisableStorage.class)
    public DisableStorage disableStorage(CacheProperties cacheProperties){
        if(CacheStrategyEnum.CAFFEINE.equals(cacheProperties.getCacheStrategy())){
            return new CaffeineDisableStorage();
        }
        return new RedisDisableStorage();
    }

    @Bean
    @ConfigurationProperties(value = "com.po.cache")
    @ConditionalOnMissingBean(CacheProperties.class)
    public CacheProperties cacheProperties(){
        return new CacheProperties();
    }

    @Bean
    @ConditionalOnMissingBean(DisableFactory.class)
    public DisableFactory disableFactory(CacheProperties cacheProperties,DisableStorage disableStorage){
        Map<String,DisableStorage> map = new HashMap<>();
        map.put(cacheProperties.getCacheStrategy().getStrategy(), disableStorage);
        return new DisableFactory(map);
    }

    @Bean
    @ConditionalOnMissingBean(CaptchaCache.class)
    public CaptchaCache captchaCache(CacheProperties cacheProperties){
        return new CaptchaCache(cacheProperties.getCacheStrategy(),cacheProperties.getExpireTime(),cacheProperties.getExpireTimeUnit());
    }

    @Bean
    @ConditionalOnMissingBean(LoginDeviceCache.class)
    public LoginDeviceCache loginDeviceCache(CacheProperties cacheProperties){
        return new LoginDeviceCache(cacheProperties.getCacheStrategy(),cacheProperties.getExpireTime(),cacheProperties.getExpireTimeUnit());
    }

    @Bean
    @ConditionalOnMissingBean(SysUserCache.class)
    public SysUserCache sysUserCache(CacheProperties cacheProperties, SysUserRepository sysUserRepository){
        return new SysUserCache(cacheProperties.getCacheStrategy(),cacheProperties.getExpireTime(),cacheProperties.getExpireTimeUnit(),sysUserRepository);
    }

    @Bean
    @ConditionalOnMissingBean(SysUserMenuCache.class)
    public SysUserMenuCache sysUserMenuCache(CacheProperties cacheProperties, SysMenuRepository sysMenuRepository){
        return new SysUserMenuCache(cacheProperties.getCacheStrategy(),cacheProperties.getExpireTime(),cacheProperties.getExpireTimeUnit(),sysMenuRepository);
    }

    @Bean
    @ConditionalOnMissingBean(SysUserRoleCache.class)
    public SysUserRoleCache sysUserRoleCache(CacheProperties cacheProperties, SysRoleRepository sysRoleRepository){
        return new SysUserRoleCache(cacheProperties.getCacheStrategy(),cacheProperties.getExpireTime(),cacheProperties.getExpireTimeUnit(),sysRoleRepository);
    }

    @Bean
    @ConditionalOnMissingBean(TokenCache.class)
    public TokenCache tokenCache(CacheProperties cacheProperties, JWTProperties jwtProperties){
        return new TokenCache(cacheProperties.getCacheStrategy(),jwtProperties.getTimeout(), TimeUnit.SECONDS);
    }

    @Bean
    @ConditionalOnMissingBean(AuthCache.class)
    public AuthCache authCache(CacheProperties cacheProperties){
        return new AuthCache(cacheProperties.getCacheStrategy(),cacheProperties.getExpireTime(),cacheProperties.getExpireTimeUnit());
    }


}
