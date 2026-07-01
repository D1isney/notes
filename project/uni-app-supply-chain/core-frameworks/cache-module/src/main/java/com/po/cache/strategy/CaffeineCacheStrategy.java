package com.po.cache.strategy;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

import java.util.concurrent.TimeUnit;

public class CaffeineCacheStrategy<IN, OUT> extends AbstractCaffeineCacheStrategy<IN, OUT> {


    public CaffeineCacheStrategy(long expiredTime, TimeUnit timeUnit) {
        super(expiredTime, timeUnit);
    }

    @Override
    protected Cache<IN, CaffeineCacheObject<OUT>> cache(long expiredTime, TimeUnit timeUnit) {
        CommonExpiry<IN, OUT> expiry = new CommonExpiry<>();
        return Caffeine.newBuilder()
                .expireAfter(expiry)
//                .expireAfterWrite(expiredTime, TimeUnit.SECONDS)
                .build();
    }
}