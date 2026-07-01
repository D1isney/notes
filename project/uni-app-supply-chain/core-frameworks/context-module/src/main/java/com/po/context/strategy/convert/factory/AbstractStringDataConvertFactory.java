package com.po.context.strategy.convert.factory;

import com.po.context.strategy.convert.basic.*;

public abstract class AbstractStringDataConvertFactory {


    private static final StringDataConvertStrategyFactory<?> stringDataConvertStrategyFactory = new StringDataConvertStrategyFactory<>();
    //注册转换器
    static {
        stringDataConvertStrategyFactory.registerStrategy(String.class,new StringDataConvertStrategy());
        stringDataConvertStrategyFactory.registerStrategy(Boolean.class,new StringBoolDataConvertStrategy());
        stringDataConvertStrategyFactory.registerStrategy(Byte.class,new StringByteDataConvertStrategy());
        stringDataConvertStrategyFactory.registerStrategy(Character.class,new StringCharDataConvertStrategy());
        stringDataConvertStrategyFactory.registerStrategy(Double.class,new StringDoubleDataConvertStrategy());
        stringDataConvertStrategyFactory.registerStrategy(Integer.class,new StringIntegerDataConvertStrategy());
        stringDataConvertStrategyFactory.registerStrategy(Long.class,new StringLongDataConvertStrategy());
        stringDataConvertStrategyFactory.registerStrategy(Short.class,new StringShortDataConvertStrategy());
    }


    public static <T> T getTarget(Class<T> clazz,String value) {
        return (T) stringDataConvertStrategyFactory.convert(clazz,value);
    }


    public static  Object getObject(Class<?> clazz,String value) {
        return stringDataConvertStrategyFactory.convert(clazz,value);
    }



}
