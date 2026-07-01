package com.po.context.constant.auth;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 短信类型枚举类，用于定义不同的短信类型及其对应的策略。
 *
 * <p>该枚举类提供了测试短信类型。
 * 每种短信类型都有对应的类型编码和策略值，方便在系统中进行短信类型的识别和处理。</p>
 *
 * <p>此外，该枚举类还提供了一个静态的缓存映射，用于快速查找短信类型的枚举值。</p>
 *
 */
public enum SmsTypeEnum {
    /**
     * 测试短信类型。
     *
     * <p>用于测试短信发送功能的短信类型，对应的策略为testStrategy。</p>
     */
    TEST("test", "testStrategy");

    /**
     * 短信类型的类型编码。
     */
    private final String type;
    /**
     * 短信类型的策略值。
     */
    private final String value;

    /**
     * 枚举值的缓存映射。
     *
     * <p>用于存储类型编码到枚举值的映射，提高查找效率。</p>
     */
    private static final Map<String, SmsTypeEnum> CACHE;

    /**
     * 静态初始化块，构建类型编码到枚举值的映射缓存。
     */
    static {
        // 构建类型编码到枚举值的映射缓存
        CACHE = Arrays.stream(SmsTypeEnum.values()).collect(Collectors.toMap(SmsTypeEnum::getType, Function.identity()));
    }

    /**
     * 根据类型编码获取对应的枚举值。
     *
     * @param type 类型编码。
     * @return 返回对应的枚举值，如果未找到则返回null。
     */
    public static SmsTypeEnum get(String type) {
        return CACHE.get(type);
    }

    /**
     * 构造方法，初始化短信类型的类型编码和策略值。
     *
     * @param type 短信类型的类型编码。
     * @param value 短信类型的策略值。
     */
    SmsTypeEnum(String type, String value) {
        this.type = type;
        this.value = value;
    }

    /**
     * 获取短信类型的类型编码。
     *
     * @return 返回短信类型的类型编码。
     */
    public String getType() {
        return type;
    }

    /**
     * 获取短信类型的策略值。
     *
     * @return 返回短信类型的策略值。
     */
    public String getValue() {
        return value;
    }
}