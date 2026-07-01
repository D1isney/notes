package com.po.context.constant;

import com.po.context.common.enums.CommonEnum;

public enum PLCStatusEnum implements CommonEnum {

    UN_CONNECT(0,"未连接",""),
    CONNECTING(1,"连接中",""),
    CONNECTED(2,"已连接",""),
    FAIL(3,"连接失败",""),
    ;
    private final int code;
    private final String msg;
    private final String i18nKey;

    PLCStatusEnum(int code, String msg, String i18nKey) {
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
