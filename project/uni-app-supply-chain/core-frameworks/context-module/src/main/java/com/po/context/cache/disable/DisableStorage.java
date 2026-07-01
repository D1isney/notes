package com.po.context.cache.disable;

import java.util.concurrent.TimeUnit;

/**
 * 禁用存储接口。
 * <p>
 * 该接口定义了禁用存储的基本操作，包括：
 * <ul>
 *     <li>检查用户是否被禁用：{@link #userIdDisable(Long)}。</li>
 *     <li>设置用户禁用状态：{@link #setUserDisable(Long, long, TimeUnit)}。</li>
 *     <li>移除用户禁用缓存：{@link #removeUserDisableCache(Long)}。</li>
 * </ul>
 * </p>
 * <p>
 * 实现该接口的类需要提供具体的缓存存储逻辑。
 * </p>
 *
 * @see com.po.cache.disable.CaffeineDisableStorage
 * @see com.po.cache.disable.RedisDisableStorage
 */

public interface DisableStorage {
    /**
     * 检查用户是否被禁用。
     * <p>
     * 该方法检查指定用户是否被禁用，并返回禁用状态。
     * </p>
     *
     * @param key 用户的唯一标识
     * @return 如果用户被禁用，则返回true；否则返回false
     */
    Boolean userIdDisable(Long key);

    /**
     * 设置用户禁用状态。
     * <p>
     * 该方法设置指定用户的禁用状态，并指定禁用时间。
     * </p>
     *
     * @param key 用户的唯一标识
     * @param disableTime 禁用时间
     * @param timeUnit 禁用时间的单位
     */
    void setUserDisable(Long key, long disableTime, TimeUnit timeUnit);

    /**
     * 移除用户禁用缓存。
     * <p>
     * 该方法从缓存中移除指定用户的禁用状态。
     * </p>
     *
     * @param key 用户的唯一标识
     */
    void removeUserDisableCache(Long key);
}