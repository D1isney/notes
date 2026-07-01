package com.po.cache.strategy;

import java.util.concurrent.TimeUnit;

/**
 * caffeine 缓存key包装类
 * @param <T>
 */
public class CaffeineCacheObject<T> {

    private final T data;

    private final long expire;

    private final TimeUnit unit;

    public CaffeineCacheObject(T data, long time, TimeUnit unit) {
        this.data = data;
        this.expire = time;
        this.unit = unit;
    }

    public T getData() {
        return data;
    }

    public long getExpire() {
        return expire;
    }

    public TimeUnit getUnit() {
        return unit;
    }
}
