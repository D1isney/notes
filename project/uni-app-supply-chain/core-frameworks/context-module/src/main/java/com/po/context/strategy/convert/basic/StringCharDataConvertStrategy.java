package com.po.context.strategy.convert.basic;

import com.po.context.constant.CharacterConstants;

public class StringCharDataConvertStrategy extends AbstractStringPrimitiveDateConvertStrategy<Character> {


    @Override
    protected Character doConvert(String source) {
        return source.charAt(0);
    }

    @Override
    protected Character onStringValueEmpty() {
        return CharacterConstants.CHAR_EMPTY;
    }

    @Override
    public boolean support(Class<?> support) {
        return Character.class.equals(support) || char.class.equals(support);
    }
}
