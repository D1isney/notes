package com.po.cache.disable;

import com.po.context.cache.disable.DisableStorage;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

public class RedisDisableStorage implements DisableStorage {
    /**
     * 检查用户是否被禁用。
     * <p>
     * 该方法检查指定用户是否被禁用，并返回禁用状态。
     * </p>
     *
     * @param key 用户的唯一标识
     * @return 如果用户被禁用，则返回true；否则返回false
     */
    @Override
    public Boolean userIdDisable(Long key) {
        return null;
    }

    /**
     * 设置用户禁用状态。
     * <p>
     * 该方法设置指定用户的禁用状态，并指定禁用时间。
     * </p>
     *
     * @param key         用户的唯一标识
     * @param disableTime 禁用时间
     * @param timeUnit    禁用时间的单位
     */
    @Override
    public void setUserDisable(Long key, long disableTime, TimeUnit timeUnit) {

    }

    /**
     * 移除用户禁用缓存。
     * <p>
     * 该方法从缓存中移除指定用户的禁用状态。
     * </p>
     *
     * @param key 用户的唯一标识
     */
    @Override
    public void removeUserDisableCache(Long key) {

    }
}