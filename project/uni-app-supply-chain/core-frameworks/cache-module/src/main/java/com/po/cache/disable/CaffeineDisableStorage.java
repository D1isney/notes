package com.po.cache.disable;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.po.context.cache.disable.DisableStorage;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * 使用Caffeine实现的禁用存储组件。
 * <p>
 * 该类提供了一个禁用存储的实现，用于存储和管理用户的禁用状态。
 * 它使用Caffeine缓存库来实现缓存功能，支持设置不同的过期时间。
 * </p>
 * <p>
 * 主要功能包括：
 * <ul>
 *     <li>设置用户禁用状态：通过{@link #setUserDisable(Long, long, TimeUnit)}方法设置用户的禁用状态和过期时间。</li>
 *     <li>检查用户是否禁用：通过{@link #userIdDisable(Long)}方法检查用户是否被禁用。</li>
 *     <li>移除用户禁用缓存：通过{@link #removeUserDisableCache(Long)}方法移除用户的禁用缓存。</li>
 * </ul>
 * </p>
 *
 * @see DisableStorage
 * @see Caffeine
 */
public class CaffeineDisableStorage implements DisableStorage {

    /**
     * 使用ConcurrentHashMap存储不同过期时间的缓存实例。
     */
    private final Map<Long, Cache<Long, Date>> cacheMap = new ConcurrentHashMap<>();

    /**
     * 设置用户禁用状态。
     * <p>
     * 该方法根据给定的过期时间创建或获取缓存实例，并将用户的禁用状态存储在缓存中。
     * </p>
     *
     * @param key 用户的唯一标识
     * @param time 过期时间
     * @param timeUnit 过期时间的单位
     */
    @Override
    public void setUserDisable(Long key, long time, TimeUnit timeUnit) {
        // 获取对应过期时间的缓存实例，如果不存在则创建新的
        Cache<Long, Date> cache = cacheMap.computeIfAbsent(key, k ->
                Caffeine.newBuilder()
                        .expireAfterWrite(time, timeUnit)
                        .build()
        );
        cacheMap.put(key, cache);
        // 根据TimeUnit计算时间，然后计算过期时间
        long seconds = timeUnit.toSeconds(time);
        Date date = new Date();
        // 时间相加
        date.setTime(date.getTime() + seconds * 1000);
        cache.put(key, date);
    }

    /**
     * 检查用户是否禁用。
     * <p>
     * 该方法检查缓存中是否存在用户的禁用状态。
     * </p>
     *
     * @param key 用户的唯一标识
     * @return 如果用户被禁用，则返回true；否则返回false
     */
    @Override
    public Boolean userIdDisable(Long key) {
        return cacheMap.get(key) != null;
    }

    /**
     * 移除用户禁用缓存。
     * <p>
     * 该方法从缓存中移除用户的禁用状态。
     * </p>
     *
     * @param key 用户的唯一标识
     */
    @Override
    public void removeUserDisableCache(Long key) {
        cacheMap.remove(key);
    }
}