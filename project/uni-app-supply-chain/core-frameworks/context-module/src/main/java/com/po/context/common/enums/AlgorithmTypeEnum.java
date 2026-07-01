package com.po.context.common.enums;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 算法类型枚举，用于定义支持的加密算法类型。
 * <p>
 * 该枚举定义了算法类型，每种类型都有一个对应的策略类。
 * 它提供了一个静态方法来根据算法类型获取对应的枚举值，并且构建了一个缓存映射来加速查找。
 * </p>
 * <p>
 * 枚举值的缓存映射{@link #CACHE}用于存储算法类型字符串到枚举值的映射，以便于快速查找。
 * </p>
 *
 * @see AlgorithmTypeEnum#get(String)
 */
public enum AlgorithmTypeEnum {

    /**
     * RSA算法类型。
     */
    RSA("RSA", "rsaAlgorithmStrategy"),

    /**
     * AES算法类型。
     */
    AES("AES", "AesAlgorithmStrategy");

    /**
     * 算法类型字符串。
     */
    private final String algorithm;

    /**
     * 对应的策略类名称。
     */
    private final String value;

    /**
     * 枚举值的缓存映射。
     * <p>
     * 用于存储算法类型字符串到枚举值的映射。
     * </p>
     */
    private static final Map<String, AlgorithmTypeEnum> CACHE;

    /**
     * 静态初始化块，用于构建缓存映射。
     */
    static {
        // 构建算法类型到枚举值的映射缓存
        CACHE = Arrays.stream(AlgorithmTypeEnum.values()).collect(Collectors.toMap(AlgorithmTypeEnum::getAlgorithm, Function.identity()));
    }

    /**
     * 根据算法类型获取对应的枚举值。
     *
     * @param type 算法类型字符串
     * @return 对应的枚举值
     */
    public static AlgorithmTypeEnum get(String type) {
        return CACHE.get(type);
    }

    /**
     * 构造函数，用于创建算法类型枚举值。
     *
     * @param algorithm 算法类型字符串
     * @param value 对应的策略类名称
     */
    AlgorithmTypeEnum(String algorithm, String value) {
        this.algorithm = algorithm;
        this.value = value;
    }

    /**
     * 获取算法类型字符串。
     *
     * @return 算法类型字符串
     */
    public String getAlgorithm() {
        return algorithm;
    }

    /**
     * 获取对应的策略类名称。
     *
     * @return 对应的策略类名称
     */
    public String getValue() {
        return value;
    }
}