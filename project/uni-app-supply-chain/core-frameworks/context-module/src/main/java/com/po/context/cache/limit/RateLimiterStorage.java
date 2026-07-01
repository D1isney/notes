package com.po.context.cache.limit;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 速率限制存储接口。
 * <p>
 * 该接口定义了速率限制存储的基本操作，用于管理和跟踪请求的计数。
 * 实现该接口的类需要提供具体的请求计数逻辑。
 * </p>
 *
 * @see AtomicInteger 用于表示请求计数的原子整数
 * @see TimeUnit 用于表示时间单位的枚举
 */
public interface RateLimiterStorage {
    /**
     * 获取请求计数。
     * <p>
     * 该方法根据给定的键、时间和时间单位获取请求计数。
     * 如果键不存在，则创建一个新的请求计数器。
     * </p>
     *
     * @param key 请求的键，通常基于用户ID或IP地址
     * @param time 时间窗口的大小
     * @param timeUnit 时间窗口的单位
     * @return 请求计数器
     */
    AtomicInteger getRequestCount(String key, int time, TimeUnit timeUnit);
}