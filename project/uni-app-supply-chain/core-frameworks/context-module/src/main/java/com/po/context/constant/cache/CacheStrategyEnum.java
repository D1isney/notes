package com.po.context.constant.cache;

/**
 * 缓存类型枚举。
 * <p>
 * 该枚举定义了支持的缓存类型，包括：
 * <ul>
 *     <li>Redis缓存：使用Redis作为缓存存储。</li>
 *     <li>本地缓存：使用本地内存作为缓存存储。</li>
 * </ul>
 * </p>
 * <p>
 * 通过枚举的实例可以获取对应的缓存类型字符串。
 * </p>
 */
public enum CacheStrategyEnum {

    REDIS("redis"),

    CAFFEINE("caffeine"),;

    /**
     * 缓存类型的字符串表示。
     */
    private final String strategy;

    /**
     * 构造函数，用于创建缓存类型枚举实例。
     *
     * @param strategy 缓存类型的字符串表示
     */
    CacheStrategyEnum(String strategy) {
        this.strategy = strategy;
    }

    /**
     * 获取缓存类型的字符串表示。
     *
     * @return 缓存类型的字符串
     */
    public String getStrategy() {
        return strategy;
    }
}