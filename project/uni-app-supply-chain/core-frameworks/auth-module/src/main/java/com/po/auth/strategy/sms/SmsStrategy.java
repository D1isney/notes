package com.po.auth.strategy.sms;

import com.po.auth.domain.vo.CaptchaVO;

/**
 * 短信策略接口，定义发送短信验证码的方法。
 *
 * <p>该接口用于不同短信发送方式的实现，例如使用不同的短信服务提供商或API。</p>
 *
 * <p>实现该接口的类需要提供具体的发送逻辑，用于向指定的手机号码发送验证码。</p>
 */
public interface SmsStrategy {

    /**
     * 向指定的手机号码发送短信验证码。
     *
     * @param phoneNumber 接收短信验证码的手机号码。
     * @return 短信验证码视图对象，包含验证码信息。
     */
    CaptchaVO sendCode(String phoneNumber);
}