package com.po.context.strategy.convert.basic;


import java.nio.charset.StandardCharsets;

public class StringByteDataConvertStrategy extends AbstractStringPrimitiveDateConvertStrategy<Byte> {


    @Override
    protected Byte doConvert(String source) {
        byte[] bytes = source.getBytes(StandardCharsets.UTF_8);
        return bytes.length > 0 ? bytes[0] : 0;
    }

    @Override
    protected Byte onStringValueEmpty() {
        return 0;
    }

    @Override
    public boolean support(Class<?> support) {
        return Byte.class.equals(support) || byte.class.equals(support);
    }
}
