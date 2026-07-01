package com.po.context.strategy.convert.factory;

import com.po.context.strategy.convert.basic.AbstractStringPrimitiveDateConvertStrategy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StringDataConvertStrategyFactory<T> extends AbstractStringDataConvertStrategyFactory<T>{

    @Override
    protected Map<Class<?>, List<AbstractStringPrimitiveDateConvertStrategy<?>>> getStrategies() {
        return new HashMap<>();
    }

}
