package com.po.context.constant.communication;

public enum VarianleDataEnum {


    TYPE_BOOLEAN("Bool", (short)1, Boolean.TYPE, boolean[].class),
    TYPE_BYTE("Byte", (short)1, Byte.TYPE, byte[].class),
    TYPE_INT16("Int16", (short)2, Short.TYPE, short[].class),
    TYPE_INT32("Int32", (short)4, Integer.TYPE, int[].class),
    TYPE_INT64("Int64", (short)8, Long.TYPE, long[].class),
    TYPE_FLOAT("Float", (short)4, Float.TYPE, float[].class),
    TYPE_DOUBLE("Double", (short)8, Double.TYPE, double[].class)
    ;

    private final String method;
    private short length;
    private final Class<?> type;
    private final Class<?> typeArray;

    VarianleDataEnum(String method, short length, Class<?> type, Class<?> typeArray) {
        this.method = method;
        this.length = length;
        this.type = type;
        this.typeArray = typeArray;
    }

    public String getMethod() {
        return this.method;
    }

    public short getLength() {
        return this.length;
    }

    public void setLength(short length) {
        this.length = length;
    }

    public Class<?> getType() {
        return this.type;
    }

    public Class<?> getTypeArray() {
        return this.typeArray;
    }


}
