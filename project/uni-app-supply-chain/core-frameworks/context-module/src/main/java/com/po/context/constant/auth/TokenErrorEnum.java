package com.po.context.constant.auth;

import com.po.context.common.enums.CommonEnum;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Token错误类型枚举类，用于定义与Token相关的各种错误情况。
 *
 * <p>该枚举类实现了CommonEnum接口，提供了错误代码和错误信息的标准化表示。
 * 每种错误类型都有对应的错误代码和描述信息，方便在系统中进行错误处理和日志记录。</p>
 *
 * <p>枚举值包括Token异常、Token无效、Token过期、Token被顶下线、Token被踢下线、Token被封禁、Token解析异常等。</p>
 *
 */
public enum TokenErrorEnum implements CommonEnum {
    /**
     * 未能从请求中读取到Token。
     */
    NOT_TOKEN(600, "未能从请求中读取到token","could.not.read.token.from.request"),
    /**
     * Token无效。
     */
    INVALID_TOKEN(601, "token无效","invalid.token"),
    /**
     * Token已经过期。
     */
    TOKEN_TIMEOUT(602, "token已经过期","token.has.expired"),
    /**
     * Token已被顶下线。
     */
    BE_REPLACED(603, "token已被顶下线","the.token.has.been.pushed.out..procedure"),
    /**
     * Token已被踢下线。
     */
    KICK_OUT(604, "token已被踢下线","the.token.is.kicked"),
    /**
     * Token已被封禁。
     */
    DISABLE(605, "token已被封禁","the.token.has.been.banned"),
    /**
     * Token异常。
     */
    TOKEN_ERROR(606, "token异常","token.exception"),
    /**
     * Token解析异常。
     */
    TOKEN_PARSE_ERROR(607, "token解析异常","token.parsing.exception"),
    /**
     * jwt签名无效。
     */
    INVALID_KEY_ERROR(608, "jwt签名无效","the.jwt.signature.is.invalid"),
    /**
     * Token未携带前缀。
     */
    TOKEN_NOT_TAKE_PREFIX_ERROR(609, "token未携带前缀","the.token.does.not.carry.a.prefix");

    /**
     * 错误代码。
     */
    private final Integer code;
    /**
     * 错误信息。
     */
    private final String msg;

    private final String i18nKey;

    /**
     * 枚举值的缓存映射。
     *
     * <p>用于存储错误代码到枚举值的映射，提高查找效率。</p>
     */
    private static final Map<Integer, TokenErrorEnum> CACHE;

    /**
     * 静态初始化块，构建错误代码到枚举值的映射缓存。
     */
    static {
        // 构建错误代码到枚举值的映射缓存
        CACHE = Arrays.stream(TokenErrorEnum.values()).collect(Collectors.toMap(TokenErrorEnum::getCode, Function.identity()));
    }

    /**
     * 根据错误代码获取对应的枚举值。
     *
     * @param code 错误代码。
     * @return 返回对应的枚举值，如果未找到则返回null。
     */
    public static TokenErrorEnum get(Integer code) {
        return CACHE.get(code);
    }

    /**
     * 获取错误代码。
     *
     * @return 返回错误代码。
     */
    @Override
    public Integer getCode() {
        return code;
    }

    /**
     * 获取错误信息。
     *
     * @return 返回错误信息。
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
     * 构造方法，初始化错误代码和错误信息。
     *
     * @param code 错误代码。
     * @param msg 错误信息。
     */
    TokenErrorEnum(Integer code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }
}