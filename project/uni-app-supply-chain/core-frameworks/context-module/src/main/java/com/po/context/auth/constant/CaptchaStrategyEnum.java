package com.po.context.auth.constant;

/**
 * 验证码常量类。
 *
 * <p>
 *     此类定义了验证码生成和验证过程中使用的各种常量，包括验证码类型前缀、验证码ID长度、验证码过期时间以及Base64前缀。
 * </p>
 * <p>
 *     这些常量用于在验证码处理流程中保持一致的参数和值。
 * </p>
 */
public enum CaptchaStrategyEnum {


    IMAGE(CaptchaConstant.IMAGE_CAPTCHA_TYPE),
    SMS(CaptchaConstant.SMS_CAPTCHA_TYPE),
    ;

    private String strategy;

    CaptchaStrategyEnum(String strategy) {
        this.strategy = strategy;
    }

    public java.lang.String getStrategy() {
        return strategy;
    }
}