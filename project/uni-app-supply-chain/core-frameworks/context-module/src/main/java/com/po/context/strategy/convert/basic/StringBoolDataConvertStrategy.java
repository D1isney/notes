package com.po.context.strategy.convert.basic;

public class StringBoolDataConvertStrategy extends AbstractStringPrimitiveDateConvertStrategy<Boolean> {


    @Override
    protected Boolean doConvert(String source) {
        return Boolean.parseBoolean(source);
    }

    @Override
    protected Boolean onStringValueEmpty() {
        return false;
    }

    @Override
    public boolean support(Class<?> support) {
        return Boolean.class.equals(support) || boolean.class.equals(support);
    }

}
