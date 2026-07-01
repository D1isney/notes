package com.po.auth.service.impl;

import com.google.code.kaptcha.Producer;
import com.po.auth.cache.CaptchaCache;
import com.po.auth.domain.vo.CaptchaVO;
import com.po.auth.service.AuthService;
import com.po.auth.strategy.login.LoginFactory;
import com.po.auth.strategy.sms.SmsFactory;
import com.po.auth.strategy.sms.SmsStrategy;
import com.po.context.auth.IdentifyRepository;
import com.po.context.config.properties.auth.SecurityProperties;

/**
 * 认证服务实现类，提供用户登录、验证码生成和短信验证码发送等功能。
 *
 * <p>该类实现了AuthService接口，通过依赖注入的方式获取登录工厂、验证码生成器、短信工厂等组件，
 * 并根据不同的登录方式和验证码类型，调用相应的策略进行处理。</p>
 *
 * @see AuthService
 * @see LoginFactory
 * @see Producer
 * @see CaptchaCache
 * @see SmsFactory
 */
public class AuthServiceImpl implements AuthService {

    /**
     * 登录工厂，用于获取不同登录方式的策略。
     */

    /**
     * 短信工厂，用于获取不同短信发送方式的策略。
     */
    private SmsFactory smsFactory;



    public AuthServiceImpl(SmsFactory smsFactory) {
        this.smsFactory = smsFactory;
    }

    /**
     * 发送短信验证码。
     *
     * <p>根据用户输入的手机号码，调用短信策略发送短信验证码。</p>
     *
     * @param phoneNumber 手机号码。
     * @return 短信验证码视图对象，包含验证码ID和Base64编码的图像数据。
     */
    @Override
    public CaptchaVO getPhoneCaptcha(String phoneNumber) {
        SmsStrategy strategyWithType = smsFactory.getStrategyWithType();
        return strategyWithType.sendCode(phoneNumber);
    }
}