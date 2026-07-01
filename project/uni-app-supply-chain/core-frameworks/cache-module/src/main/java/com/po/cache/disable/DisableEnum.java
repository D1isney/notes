package com.po.cache.disable;

import com.po.context.constant.cache.CacheStrategyEnum;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum DisableEnum {
    REDIS(CacheStrategyEnum.REDIS.getStrategy(), "redisDisableStorage"),

    CAFFEINE(CacheStrategyEnum.CAFFEINE.getStrategy(), "caffeineDisableStorage");

    /**
     * 登录方法的类型编码。
     */
    private final String strategy;
    /**
     * 登录方法的策略值。
     */
    private final String value;
    /**
     * 枚举值的缓存映射。
     *
     * <p>用于存储类型编码到枚举值的映射，提高查找效率。</p>
     */
    private static final Map<String, DisableEnum> CACHE;

    /**
     * 静态初始化块，构建类型编码到枚举值的映射缓存。
     */
    static {
        // 构建类型编码到枚举值的映射缓存
        CACHE = Arrays.stream(DisableEnum.values()).collect(Collectors.toMap(DisableEnum::getStrategy, Function.identity()));
    }


    /**
     * 根据类型编码获取对应的枚举值。
     *
     * @param type 类型编码。
     * @return 返回对应的枚举值，如果未找到则返回null。
     */
    public static DisableEnum get(String type) {
        return CACHE.get(type);
    }

    /**
     * 构造方法，初始化登录方法的类型编码、策略值和分组类。
     *
     * @param strategy 登录方法的类型编码。
     * @param value 登录方法的策略值。
     */
    DisableEnum(String strategy, String value) {
        this.strategy = strategy;
        this.value = value;
    }

    /**
     * 获取登录方法的类型编码。
     *
     * @return 返回登录方法的类型编码。
     */
    public String getStrategy() {
        return strategy;
    }

    /**
     * 获取登录方法的策略值。
     *
     * @return 返回登录方法的策略值。
     */
    public String getValue() {
        return value;
    }

}