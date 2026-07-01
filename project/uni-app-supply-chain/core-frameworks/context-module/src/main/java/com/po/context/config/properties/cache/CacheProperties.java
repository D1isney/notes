package com.po.context.config.properties.cache;

import com.po.context.constant.cache.CacheStrategyEnum;

import java.util.concurrent.TimeUnit;

public class CacheProperties {

    /**
     * 缓存车略
     */
    private CacheStrategyEnum cacheStrategy = CacheStrategyEnum.CAFFEINE;

    private long expireTime = 6000L;

    private TimeUnit expireTimeUnit = TimeUnit.SECONDS;

    public CacheStrategyEnum getCacheStrategy() {
        return cacheStrategy;
    }

    public void setCacheStrategy(CacheStrategyEnum cacheStrategy) {
        this.cacheStrategy = cacheStrategy;
    }

    public long getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(long expireTime) {
        this.expireTime = expireTime;
    }

    public TimeUnit getExpireTimeUnit() {
        return expireTimeUnit;
    }

    public void setExpireTimeUnit(TimeUnit expireTimeUnit) {
        this.expireTimeUnit = expireTimeUnit;
    }
}
