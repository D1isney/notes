package com.po.context.strategy.convert.basic;

public class StringDoubleDataConvertStrategy extends AbstractStringPrimitiveDateConvertStrategy<Double>{

    @Override
    protected Double doConvert(String source) {
        return Double.parseDouble(source);
    }

    @Override
    protected Double onStringValueEmpty() {
        return 0.0;
    }

    @Override
    public boolean support(Class<?> support) {
        return Double.class.equals(support) || double.class.equals(support);
    }
}
