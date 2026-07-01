package com.po.context.strategy.convert.basic;

import com.po.context.constant.CharacterConstants;

public class StringDataConvertStrategy extends AbstractStringPrimitiveDateConvertStrategy<String> {


    @Override
    protected String doConvert(String source) {
        return source;
    }

    @Override
    protected String onStringValueEmpty() {
        return CharacterConstants.EMPTY;
    }


    @Override
    public boolean support(Class<?> support) {
        return String.class.equals(support);
    }
}
