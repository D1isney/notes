package com.po.auth.cache;

import com.po.auth.constant.JWTConstant;
import com.po.cache.load.AbstractLoadCache;
import com.po.context.constant.cache.CacheStrategyEnum;

import java.util.concurrent.TimeUnit;

/**
 * 令牌缓存类。
 * 此类继承自抽象非加载缓存类，用于存储和检索令牌信息。
 * 它使用Spring框架的@Component注解，表明它是一个Spring管理的组件。
 * 该缓存类主要用于提高令牌的检索效率，减少数据库或远程服务的调用。
 */
public class TokenCache extends AbstractLoadCache<String,String,String> {

    public TokenCache(CacheStrategyEnum cacheStrategyEnum, long expireTime, TimeUnit expireTimeUnit) {
        super(cacheStrategyEnum, expireTime,expireTimeUnit);
    }


    /**
     * 根据输入对象获取缓存的键。
     *
     * @param req 输入对象
     * @return 缓存键
     */
    @Override
    protected String buildKey(String req) {
        return JWTConstant.CACHE_KEY + req;
    }



}
