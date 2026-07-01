package com.po.context.strategy.convert.factory;

import cn.hutool.core.collection.CollUtil;
import com.po.context.strategy.convert.basic.AbstractStringPrimitiveDateConvertStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class AbstractStringDataConvertStrategyFactory<T> {

    private final Map<Class<?>,List<AbstractStringPrimitiveDateConvertStrategy<?>>> strategies;

    public AbstractStringDataConvertStrategyFactory() {
        strategies = getStrategies();
    }

    protected abstract Map<Class<?>,List<AbstractStringPrimitiveDateConvertStrategy<?>>> getStrategies();

    public void registerStrategy(Class<?> clazz, AbstractStringPrimitiveDateConvertStrategy<?> strategy) {
        List<AbstractStringPrimitiveDateConvertStrategy<?>> dataConvertStrategies = strategies.get(clazz);
        if(CollUtil.isEmpty(dataConvertStrategies)) {
            dataConvertStrategies = new ArrayList<>();
            strategies.put(clazz,dataConvertStrategies);
        }
        dataConvertStrategies.add(strategy);
    }

    public boolean unregisterStrategy(Class<?> clazz) {
        List<AbstractStringPrimitiveDateConvertStrategy<?>> dataConvertStrategies = strategies.get(clazz);
        if(CollUtil.isEmpty(dataConvertStrategies)) {
            return false;
        }
        return dataConvertStrategies.removeIf(strategy -> strategy.getClass() == clazz);
    }

    public boolean unregisterStrategy(Class<T> clazz, AbstractStringPrimitiveDateConvertStrategy<T> strategy) {
        List<AbstractStringPrimitiveDateConvertStrategy<?>> dataConvertStrategies = strategies.get(clazz);
        if(CollUtil.isEmpty(dataConvertStrategies)) {
            return false;
        }
        return dataConvertStrategies.remove(strategy);
    }

    public T convert(Class<?> clazz,String source) {
        List<AbstractStringPrimitiveDateConvertStrategy<?>> dataConvertStrategies = strategies.get(clazz);
        if(CollUtil.isEmpty(dataConvertStrategies)) {
            return null;
        }
        Optional<AbstractStringPrimitiveDateConvertStrategy<?>> first = dataConvertStrategies.stream().findFirst();
        AbstractStringPrimitiveDateConvertStrategy<?> stDataConvertStrategy = first.get();
        return (T) stDataConvertStrategy.convert(source);
    }


}
