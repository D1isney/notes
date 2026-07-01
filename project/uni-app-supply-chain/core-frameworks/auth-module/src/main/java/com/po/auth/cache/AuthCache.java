package com.po.auth.cache;

import com.po.auth.constant.AuthCacheConstant;
import com.po.auth.domain.entity.SysUser;
import com.po.cache.load.AbstractLoadCache;
import com.po.context.constant.cache.CacheStrategyEnum;

import java.util.concurrent.TimeUnit;

public class AuthCache extends AbstractLoadCache<String,String, SysUser> {


    public AuthCache(CacheStrategyEnum cacheStrategyEnum, long expireTime, TimeUnit expireTimeUnit) {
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
        return AuthCacheConstant.AUTH_PREFIX_KEY + req;
    }


}
