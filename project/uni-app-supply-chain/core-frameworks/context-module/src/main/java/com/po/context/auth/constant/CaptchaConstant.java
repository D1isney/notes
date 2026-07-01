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
public class CaptchaConstant {

    /**
     * 验证码类型前缀。
     *
     * <p>
     *     用于构建验证码的键，以便在缓存或其他存储中标识验证码。
     * </p>
     */
    public static final String CAPTCHA_TYPE_KEY = "captcha:";

    /**
     * 验证码ID长度。
     *
     * <p>
     *     验证码ID的字符长度，用于确保验证码的唯一性和安全性。
     * </p>
     */
    public static final Integer CAPTCHA_ID_LENGTH = 12;

    /**
     * 验证码过期时间。
     *
     * <p>
     *     验证码的有效期，单位为秒。在此时间后，验证码将不再有效。
     * </p>
     */
    public static final Long CAPTCHA_EXPIRE = 60 * 2L;

    /**
     * Base64前缀。
     *
     * <p>
     *     用于编码验证码图片的Base64字符串前缀。
     * </p>
     */
    public static final String BASE_64 = "data:image/jpeg;base64,";

    /**
     * 图片验证码类型
     */
    public static final String IMAGE_CAPTCHA_TYPE = "image";

    /**
     * 短信验证码类型
     */
    public static final String SMS_CAPTCHA_TYPE = "sms";
}