package com.po.cache.disable;

import com.po.context.cache.disable.DisableStorage;
import com.po.context.common.exception.RRException;
import com.po.context.config.properties.cache.CacheProperties;
import com.po.context.constant.cache.CacheErrorEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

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
public class DisableFactory {

    @Resource
    private CacheProperties cacheProperties;

    /**
     * 存储登录策略实现的映射，键为登录类型，值为对应的登录策略实现。
     */
    private final Map<String, DisableStorage> strategyMap = new ConcurrentHashMap<>();

    /**
     * 构造方法，通过依赖注入的方式初始化登录策略映射。
     *
     * @param strategyMap 包含所有登录策略实现的映射。
     */
    public DisableFactory(Map<String, DisableStorage> strategyMap) {
        this.strategyMap.putAll(strategyMap);
    }

    /**
     * 根据系统配置参数的类型获取具体的登录策略实现。
     *
     * <p>该方法系统配置参数的类型，从策略映射中获取对应的登录策略实现。</p>
     *
     * <p>如果未找到对应的策略实现，则抛出一个RRException异常。</p>
     *
     * @return 对应的缓存策略实现。
     */
    public DisableStorage getStrategyWithType() {
        DisableEnum disableEnum = DisableEnum.get(cacheProperties.getCacheStrategy().getStrategy());
        DisableStorage loginStrategy = strategyMap.get(disableEnum.getValue());
        Optional.ofNullable(loginStrategy).orElseThrow(() -> new RRException(CacheErrorEnum.CACHE_NONSUPPORT_ERROR));
        return loginStrategy;
    }
}
