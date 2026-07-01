package com.po.context.strategy.convert.basic;

import com.po.context.constant.NumberConstant;

public class StringIntegerDataConvertStrategy extends AbstractStringPrimitiveDateConvertStrategy<Integer> {


    @Override
    protected Integer doConvert(String source) {
        return Integer.parseInt(source);
    }

    @Override
    protected Integer onStringValueEmpty() {
        return NumberConstant.ZERO_INTEGER;
    }

    @Override
    public boolean support(Class<?> support) {
        return Integer.class.equals(support) || int.class.equals(support);
    }
}
