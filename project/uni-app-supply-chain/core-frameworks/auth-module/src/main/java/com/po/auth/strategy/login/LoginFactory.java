package com.po.auth.strategy.login;

import com.po.context.constant.auth.LoginErrorEnum;
import com.po.context.auth.constant.LoginMethodEnum;
import com.po.context.common.exception.RRException;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 登录策略工厂类，用于根据登录类型获取相应的登录策略实现。
 *
 * <p>该类使用一个ConcurrentHashMap来存储登录策略实现，确保线程安全。</p>
 *
 * <p>通过依赖注入的方式，将所有登录策略实现注入到工厂类中，然后通过getStrategyWithType方法根据登录类型获取相应的策略实现。</p>
 */
public class LoginFactory {
    /**
     * 存储登录策略实现的映射，键为登录类型，值为对应的登录策略实现。
     */
    private final Map<String, LoginStrategy> strategyMap = new ConcurrentHashMap<>();

    /**
     * 构造方法，通过依赖注入的方式初始化登录策略映射。
     *
     * @param strategyMap 包含所有登录策略实现的映射。
     */
    public LoginFactory(Map<String, LoginStrategy> strategyMap) {
        this.strategyMap.putAll(strategyMap);
    }

    /**
     * 根据登录类型获取具体的登录策略实现。
     *
     * <p>该方法根据传入的登录类型名称，从策略映射中获取对应的登录策略实现。</p>
     *
     * <p>如果未找到对应的策略实现，则抛出一个RRException异常。</p>
     *
     * @param loginStrategyName 登录类型策略名称。
     * @return 对应的登录策略实现。
     */
    public LoginStrategy getStrategyWithType(String loginStrategyName) {
        LoginMethodEnum loginMethodEnum = LoginMethodEnum.get(loginStrategyName);
        LoginStrategy loginStrategy = strategyMap.get(loginMethodEnum.getValue());
        Optional.ofNullable(loginStrategy).orElseThrow(() -> new RRException(LoginErrorEnum.SMS_STRATEGY_UNSUPPORTED));
        return loginStrategy;
    }
}
