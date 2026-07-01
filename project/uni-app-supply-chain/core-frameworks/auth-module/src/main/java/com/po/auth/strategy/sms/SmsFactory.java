package com.po.auth.strategy.sms;

import com.po.context.constant.auth.LoginErrorEnum;
import com.po.context.constant.auth.SmsTypeEnum;
import com.po.context.common.exception.RRException;
import com.po.context.config.properties.auth.SmsProperties;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;


/**
 * 短信策略工厂类，用于根据配置获取相应的短信发送策略实现。
 *
 * <p>该类使用一个ConcurrentHashMap来存储短信策略实现，确保线程安全。</p>
 *
 * <p>通过依赖注入的方式，将所有短信策略实现注入到工厂类中，然后通过getStrategyWithType方法根据配置获取相应的策略实现。</p>
 */
public class SmsFactory {

    /**
     * 短信服务的配置属性。
     */
    private SmsProperties smsProperties;

    /**
     * 存储短信策略实现的映射，键为短信类型，值为对应的短信策略实现。
     */
    private final Map<String, SmsStrategy> strategyMap = new ConcurrentHashMap<>();

    /**
     * 构造方法，通过依赖注入的方式初始化短信策略映射。
     *
     * @param strategyMap 包含所有短信策略实现的映射。
     */
    public SmsFactory(SmsProperties smsProperties,Map<String, SmsStrategy> strategyMap) {
        this.smsProperties = smsProperties;
    }



    /**
     * 获取具体的短信发送策略实现。
     *
     * <p>该方法根据配置中的短信类型，从策略映射中获取对应的短信策略实现。</p>
     *
     * <p>如果未找到对应的策略实现，则抛出一个RRException异常。</p>
     *
     * @return 对应的短信策略实现。
     */
    public SmsStrategy getStrategyWithType() {
        SmsTypeEnum smsTypeEnum = SmsTypeEnum.get(smsProperties.getType());
        SmsStrategy smsStrategy = strategyMap.get(smsTypeEnum.getValue());
        Optional.ofNullable(smsStrategy).orElseThrow(() -> new RRException(LoginErrorEnum.LOGIN_METHOD_UNSUPPORTED));
        return smsStrategy;
    }
}