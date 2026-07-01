package com.po.context.common.strategy;

import com.po.context.common.enums.AlgorithmErrorEnum;
import com.po.context.common.enums.AlgorithmTypeEnum;
import com.po.context.common.exception.RRException;
import com.po.context.strategy.encrypt.EncryptStrategy;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 加密策略工厂类，用于根据加密类型获取相应的加密策略实现。
 * <p>
 * 该类使用一个ConcurrentHashMap来存储加密策略的映射，键为加密类型的名称，值为对应的加密策略实现。
 * 它提供了一个方法来根据加密类型的名称获取相应的加密策略实现。
 * </p>
 * <p>
 * 如果请求的加密策略不存在，则抛出一个RRException异常。
 * </p>
 *
 * @see EncryptStrategy
 * @see AlgorithmTypeEnum
 * @see RRException
 * @see AlgorithmErrorEnum
 */
public class EncryptStrategyFactory {

    /**
     * 存储加密策略的映射。
     */
    private final Map<String, EncryptStrategy> strategyMap = new ConcurrentHashMap<>();

    /**
     * 构造函数，用于初始化加密策略映射。
     *
     * @param strategyMap 加密策略映射
     */
    public EncryptStrategyFactory(Map<String, EncryptStrategy> strategyMap) {
        this.strategyMap.putAll(strategyMap);
    }

    /**
     * 根据加密类型获取相应的加密策略实现。
     *
     * @param algorithmName 加密类型的名称
     * @return 加密策略实现
     */
    public EncryptStrategy getStrategyWithType(String algorithmName) {
        AlgorithmTypeEnum algorithmTypeEnum = AlgorithmTypeEnum.get(algorithmName);
        EncryptStrategy algorithmStrategy = strategyMap.get(algorithmTypeEnum.getValue());
        Optional.ofNullable(algorithmStrategy).orElseThrow(() -> new RRException(AlgorithmErrorEnum.UNSUPPORTED_ALGORITHM));
        return algorithmStrategy;
    }
}