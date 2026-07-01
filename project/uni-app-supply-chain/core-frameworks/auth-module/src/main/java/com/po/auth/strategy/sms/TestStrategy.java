package com.po.auth.strategy.sms;

import cn.hutool.core.util.RandomUtil;
import com.po.auth.build.BuildCaptchaVO;
import com.po.auth.cache.CaptchaCache;
import com.po.auth.domain.vo.CaptchaVO;
import com.po.context.auth.constant.CaptchaConstant;
import jakarta.annotation.Resource;

public class TestStrategy implements SmsStrategy{

    private CaptchaCache captchaCache;

    public TestStrategy(CaptchaCache captchaCache) {
        this.captchaCache = captchaCache;
    }

    @Override
    public CaptchaVO sendCode(String phoneNumber) {
        // 生成随机id数
        String verifyCodeId = RandomUtil.randomNumbers(CaptchaConstant.CAPTCHA_ID_LENGTH);
        String captchaStr = RandomUtil.randomNumbers(4);
        captchaCache.set(verifyCodeId, captchaStr);
        return BuildCaptchaVO.buildSmsCaptcha(verifyCodeId);
    }
}
