package com.po.context.auth.valid;

import com.po.context.auth.constant.CaptchaStrategyEnum;

public interface Captcha {


    CaptchaStrategyEnum strategy();

    String verifyKey();

    String verifyCode();

}
