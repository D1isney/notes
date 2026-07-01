package com.po.context.constant.auth;

import com.po.context.common.enums.CommonEnum;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 验证码类型枚举
 */
public enum CaptchaErrorEnum implements CommonEnum {
    /**
     * 验证码id未提供
     */
    CAPTCHA_ID_NOT_PROVIDED(1100, "验证码id未提供","captcha.id.not.provided"),

    /**
     * 验证码未提供
     */
    CAPTCHA_NOT_PROVIDED(1101, "验证码未提供","captcha.not.provided"),

    /**
     * 验证码不正确
     */
    CAPTCHA_INCORRECT(1102, "验证码不正确","captcha.incorrect"),

    /**
     * 验证码已过期
     */
    CAPTCHA_EXPIRED(1103, "验证码已过期","captcha.expired"),

    /**
     * 验证码生成失败
     */
    CAPTCHA_GENERATION_FAILED(1104, "验证码生成失败","captcha.generation.failed"),

    /**
     * 验证码发送失败
     */
    CAPTCHA_SEND_FAILED(1105, "验证码发送失败","captcha.sending.failed"),

    /**
     * 验证码验证失败
     */
    CAPTCHA_VERIFICATION_FAILED(1106, "验证码验证失败","captcha.verification.failed"),

    /**
     * 验证码使用次数超限
     */
    CAPTCHA_USAGE_LIMIT_EXCEEDED(1107, "验证码使用次数超限","captcha.usage.exceeds.limit"),

    /**
     * 不支持的验证码类型
     */
    CAPTCHA_NONSUPPORT_ERROR(1108, "不支持的验证码类型","unsupported.captcha.type");

    private final Integer code;
    private final String msg;
    private final String i18nKey;

    /**
     * 枚举值的缓存映射。
     */
    private static final Map<Integer, CaptchaErrorEnum> CACHE;

    static {
        // 构建角色ID到枚举值的映射缓存
        CACHE = Arrays.stream(CaptchaErrorEnum.values()).collect(Collectors.toMap(CaptchaErrorEnum::getCode, Function.identity()));
    }

    public static CaptchaErrorEnum get(Integer code) {
        return CACHE.get(code);
    }

    @Override
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public String getI18nKey() {
        return i18nKey;
    }

    CaptchaErrorEnum(Integer code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }
}
