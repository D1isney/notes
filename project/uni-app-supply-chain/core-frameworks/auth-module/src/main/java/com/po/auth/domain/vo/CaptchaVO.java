package com.po.auth.domain.vo;

import com.po.context.auth.constant.CaptchaStrategyEnum;
import com.po.context.auth.valid.Captcha;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

/**
 * 验证码信息传输对象。
 * 用于封装验证码的相关信息，如验证码类型、验证密钥和验证码内容。
 */
@Schema(description = "验证码信息传输对象")
public class CaptchaVO implements Serializable, Captcha {

    /**
     * 验证码类型。
     * <p>
     * 例如："image" - 图片验证码; "sms" - 短信验证码
     */
    @Schema(description = "验证码类型 image - 图片验证码  sms - 短信验证码", example = "image")
    private CaptchaStrategyEnum captchaStrategy;

    /**
     * 验证密钥。
     * <p>
     * 用于验证时的唯一标识。
     */
    @Schema(description = "验证密钥")
    private String verifyKey;

    /**
     * 验证码内容。
     * <p>
     * 实际的验证码字符串。
     */
    @Schema(description = "验证码内容")
    private String verifyCode;

    public void setCaptchaStrategy(CaptchaStrategyEnum captchaStrategy) {
        this.captchaStrategy = captchaStrategy;
    }

    public void setVerifyKey(String verifyKey) {
        this.verifyKey = verifyKey;
    }

    public void setVerifyCode(String verifyCode) {
        this.verifyCode = verifyCode;
    }

    public CaptchaStrategyEnum getCaptchaStrategy() {
        return captchaStrategy;
    }

    public String getVerifyKey() {
        return verifyKey;
    }

    public String getVerifyCode() {
        return verifyCode;
    }

    @Override
    public CaptchaStrategyEnum strategy() {
        return captchaStrategy;
    }

    @Override
    public String verifyKey() {
        return verifyKey;
    }

    @Override
    public String verifyCode() {
        return verifyCode;
    }
}
