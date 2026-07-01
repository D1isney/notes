package com.po.context.strategy.convert.basic;

public class StringLongDataConvertStrategy extends AbstractStringPrimitiveDateConvertStrategy<Long>{

    @Override
    protected Long doConvert(String source) {
        return Long.parseLong(source);
    }

    @Override
    protected Long onStringValueEmpty() {
        return 0L;
    }

    @Override
    public boolean support(Class<?> support) {
        return Long.class.equals(support) || long.class.equals(support);
    }
}
