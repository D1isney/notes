package com.po.context.constant.auth;

import com.po.context.common.enums.CommonEnum;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Token状态类型枚举类，用于定义Token的不同状态及其对应的描述信息。
 *
 * <p>该枚举类实现了CommonEnum接口，提供了状态代码和状态信息的标准化表示。
 * 每种状态都有对应的状态代码和描述信息，方便在系统中进行Token状态的识别和处理。</p>
 *
 * <p>枚举值包括Token无效、Token过期、Token被顶下线、Token被踢下线、Token被封禁、Token异常、Token解析异常、jwt签名无效、Token未携带前缀等。</p>
 *
 */
public enum TokenStatusEnum implements CommonEnum {
    /**
     * Token无效。
     */
    INVALID_TOKEN(-1, "token无效","invalid.token"),
    /**
     * Token已经过期。
     */
    TOKEN_TIMEOUT(-2, "token已经过期","token.has.expired"),
    /**
     * Token已被顶下线。
     */
    BE_REPLACED(-3, "token已被顶下线","the.token.has.been.pushed.out..procedure"),
    /**
     * Token已被踢下线。
     */
    KICK_OUT(-4, "token已被踢下线","the.token.is.kicked"),
    /**
     * Token已被封禁。
     */
    DISABLE(-5, "token已被封禁","the.token.has.been.banned"),
    /**
     * Token异常。
     */
    TOKEN_ERROR(-6, "token异常","token.exception"),
    /**
     * Token解析异常。
     */
    TOKEN_PARSE_ERROR(-7, "token解析异常","token.parsing.exception"),
    /**
     * jwt签名无效。
     */
    INVALID_KEY_ERROR(-8, "jwt签名无效","the.jwt.signature.is.invalid"),
    /**
     * Token未携带前缀。
     */
    TOKEN_NOT_TAKE_PREFIX_ERROR(-9, "token未携带前缀","the.token.does.not.carry.a.prefix");

    /**
     * 状态代码。
     */
    private final Integer code;
    /**
     * 状态信息。
     */
    private final String msg;

    private final String i18nKey;

    /**
     * 枚举值的缓存映射。
     *
     * <p>用于存储状态代码到枚举值的映射，提高查找效率。</p>
     */
    private static final Map<Integer, TokenStatusEnum> CACHE;

    /**
     * 静态初始化块，构建状态代码到枚举值的映射缓存。
     */
    static {
        // 构建状态代码到枚举值的映射缓存
        CACHE = Arrays.stream(TokenStatusEnum.values()).collect(Collectors.toMap(TokenStatusEnum::getCode, Function.identity()));
    }

    /**
     * 根据状态代码获取对应的枚举值。
     *
     * @param code 状态代码。
     * @return 返回对应的枚举值，如果未找到则返回null。
     */
    public static TokenStatusEnum get(Integer code) {
        return CACHE.get(code);
    }

    /**
     * 获取状态代码。
     *
     * @return 返回状态代码。
     */
    @Override
    public Integer getCode() {
        return code;
    }

    /**
     * 获取状态信息。
     *
     * @return 返回状态信息。
     */
    @Override
    public String getMsg() {
        return msg;
    }


    @Override
    public String getI18nKey() {
        return i18nKey;
    }
    /**
     * 构造方法，初始化状态代码和状态信息。
     *
     * @param code 状态代码。
     * @param msg 状态信息。
     */
    TokenStatusEnum(Integer code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }
}