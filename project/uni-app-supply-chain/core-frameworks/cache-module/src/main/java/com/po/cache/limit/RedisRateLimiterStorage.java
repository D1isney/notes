package com.po.cache.limit;

import com.po.context.cache.limit.RateLimiterStorage;
import org.springframework.stereotype.Component;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class RedisRateLimiterStorage implements RateLimiterStorage {
    /**
     * 获取请求计数。
     * <p>
     * 该方法根据给定的键、时间和时间单位获取请求计数。
     * 如果键不存在，则创建一个新的请求计数器。
     * </p>
     *
     * @param key      请求的键，通常基于用户ID或IP地址
     * @param time     时间窗口的大小
     * @param timeUnit 时间窗口的单位
     * @return 请求计数器
     */
    @Override
    public AtomicInteger getRequestCount(String key, int time, TimeUnit timeUnit) {
        return null;
    }
    //
    //private final StringRedisTemplate redisTemplate;
    //
    //public RedisRateLimiterStorage(StringRedisTemplate redisTemplate) {
    //    this.redisTemplate = redisTemplate;
    //}
    //
    //@Override
    //public AtomicInteger getRequestCount(String key, int time, TimeUnit timeUnit) {
    //    // 使用 Redis 的 INCR 命令递增计数，并返回递增后的值
    //    Long count = redisTemplate.opsForValue().increment(key);
    //
    //    // 如果是首次创建该键，设置过期时间
    //    if (count != null && count == 1) {
    //        // 设置过期时间，只在第一次创建时生效
    //        redisTemplate.expire(key, time, TimeUnit.MINUTES);
    //    }
    //
    //    return new AtomicInteger(count.intValue());
    //}
    //
}