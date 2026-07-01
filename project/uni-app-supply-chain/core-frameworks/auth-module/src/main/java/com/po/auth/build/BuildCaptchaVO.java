package com.po.auth.build;

import com.po.auth.domain.vo.CaptchaVO;
import com.po.context.auth.constant.CaptchaStrategyEnum;

/**
 * 验证码构建工具类。
 *
 * 此类提供了构建不同类型的验证码对象的方法。验证码对象包含验证码类型、验证密钥和验证码内容。
 * 通过此类，可以方便地生成短信验证码和普通验证码。
 */
public class BuildCaptchaVO {

    /**
     * 构建一个完整的验证码对象。
     *
     * 该方法根据提供的验证码类型、验证密钥和验证码内容创建一个新的验证码对象。
     *
     * @param verifyKey 验证码的验证密钥。
     * @param verifyCode 验证码的内容。
     * @return 返回构建好的验证码对象。
     */
    public static CaptchaVO buildCaptcha(String verifyKey, String verifyCode) {
        CaptchaVO captchaVO = new CaptchaVO();
        captchaVO.setCaptchaStrategy(CaptchaStrategyEnum.IMAGE);
        captchaVO.setVerifyKey(verifyKey);
        captchaVO.setVerifyCode(verifyCode);
        return captchaVO;
    }

    /**
     * 构建一个短信验证码对象。
     *
     * 该方法仅需要验证密钥来创建一个短信验证码对象，适用于短信验证码的场景。
     *
     * @param verifyKey 验证码的验证密钥。
     * @return 返回构建好的短信验证码对象。
     */
    public static CaptchaVO buildSmsCaptcha(String verifyKey) {
        CaptchaVO captchaVO = new CaptchaVO();
        captchaVO.setCaptchaStrategy(CaptchaStrategyEnum.SMS);
        captchaVO.setVerifyKey(verifyKey);
        return captchaVO;
    }

}