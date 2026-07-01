package com.po.context.constant.auth;

public enum RequestMethodEnum {

    GET("GET"),


    POST("POST"),


    PUT("PUT"),


    PATCH("PATCH"),


    DELETE("DELETE"),


    ALL("All");

    RequestMethodEnum(String type) {
        this.type = type;
    }

    /**
     * Request 类型
     */
    private final String type;

    public String getType(){
        return type;
    }

    public static RequestMethodEnum find(String type) {
        for (RequestMethodEnum value : RequestMethodEnum.values()) {
            if (type.equals(value.getType())) {
                return value;
            }
        }
        return ALL;
    }

}
