package com.po.cache.limit;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.po.context.cache.limit.RateLimiterStorage;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 使用Caffeine实现的速率限制存储组件。
 * <p>
 * 该类提供了一个基于Caffeine缓存库的速率限制存储实现。
 * 它使用一个ConcurrentHashMap来存储不同过期时间的缓存实例，每个实例对应一个特定的时间窗口。
 * </p>
 * <p>
 * 主要功能包括：
 * <ul>
 *     <li>获取请求计数：通过{@link #getRequestCount(String, int, TimeUnit)}方法获取或创建请求计数器。</li>
 * </ul>
 * </p>
 *
 * @see RateLimiterStorage
 * @see Caffeine
 * @see ConcurrentHashMap
 * @see AtomicInteger
 */
public class CaffeineRateLimiterStorage implements RateLimiterStorage {

    /**
     * 存储不同过期时间的缓存实例的Map。
     */
    private final Map<Integer, Cache<String, AtomicInteger>> cacheMap = new ConcurrentHashMap<>();

    /**
     * 获取请求计数。
     * <p>
     * 该方法根据给定的键、时间和时间单位获取请求计数。
     * 如果对应时间窗口的缓存实例不存在，则创建一个新的缓存实例。
     * 如果键不存在，则创建一个新的请求计数器，并将其设置为1。
     * </p>
     *
     * @param key 请求的键，通常基于用户ID或IP地址
     * @param time 时间窗口的大小
     * @param timeUnit 时间窗口的单位
     * @return 请求计数器
     */
    @Override
    public AtomicInteger getRequestCount(String key, int time, TimeUnit timeUnit) {
        // 转换为分钟
        int durationInMinutes = (int) timeUnit.toMinutes(time);
        // 获取对应过期时间的缓存实例，如果不存在则创建新的
        Cache<String, AtomicInteger> cache = cacheMap.computeIfAbsent(durationInMinutes, d ->
                Caffeine.newBuilder()
                        .expireAfterWrite(durationInMinutes, TimeUnit.MINUTES)
                        .build()
        );
        // 返回缓存中的计数器对象
        return cache.get(key, k -> new AtomicInteger(1));
    }
}