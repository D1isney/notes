package com.po.context.strategy.convert.basic;

public class StringShortDataConvertStrategy extends AbstractStringPrimitiveDateConvertStrategy<Short> {


    @Override
    protected Short doConvert(String source) {
        return Short.parseShort(source);
    }

    @Override
    protected Short onStringValueEmpty() {
        return 0;
    }

    @Override
    public boolean support(Class<?> support) {
        return Short.class.equals(support) || short.class.equals(support);
    }
}
