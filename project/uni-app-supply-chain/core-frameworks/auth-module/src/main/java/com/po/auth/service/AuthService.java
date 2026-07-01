package com.po.auth.service;

import com.po.context.auth.valid.VerificationCodeMatch;
import com.po.auth.domain.vo.CaptchaVO;
import com.po.context.auth.login.form.LoginFormDTO;
import com.po.context.auth.login.vo.LoginVO;

/**
 * 认证服务接口，定义了登录、获取验证码等认证相关操作。
 *
 * <p>该接口提供了登录、获取验证码和获取手机验证码的方法，用于实现用户的认证流程。</p>
 *
 */
public interface AuthService {

    /**
     * 用户登录方法。
     *
     * <p>根据传入的登录参数DTO，进行用户身份验证，并返回登录视图对象。</p>
     *
     * @return 返回登录视图对象。
     */

    CaptchaVO getPhoneCaptcha(String phoneNumber);
}