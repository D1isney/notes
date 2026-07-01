package com.po.context.constant.cache;

import com.po.context.common.enums.CommonEnum;

public enum CacheErrorEnum implements CommonEnum {
    /**
     * 缓存配置错误
     */
    CACHE_NONSUPPORT_ERROR(3008, "不支持的缓存类型",""),

    ;

    private final Integer code;
    private final String msg;
    private final String i18nKey;

    CacheErrorEnum(int code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public String getI18nKey() {
        return i18nKey;
    }
}
