package com.po.context.strategy.convert.basic;

import cn.hutool.core.util.StrUtil;
import com.po.context.strategy.Support;
import com.po.context.strategy.convert.DataConvertStrategy;

public abstract class AbstractStringPrimitiveDateConvertStrategy<T> implements DataConvertStrategy<String,T>, Support<Class<?>> {

    @Override
    public T convert(String source) {
        return !StrUtil.isEmpty(source) && !StrUtil.isBlank(source) ? doConvert(source) : onStringValueEmpty();
    }

    protected abstract T doConvert(final String source);

    protected abstract T onStringValueEmpty();


}
