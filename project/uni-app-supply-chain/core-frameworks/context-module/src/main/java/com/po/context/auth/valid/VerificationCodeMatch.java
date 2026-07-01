package com.po.context.auth.valid;

public interface VerificationCodeMatch {


    Captcha getCaptcha();

    boolean isMatch(Captcha captcha);

}
