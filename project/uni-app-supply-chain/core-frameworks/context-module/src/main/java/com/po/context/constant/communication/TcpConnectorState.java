package com.po.context.constant.communication;

import com.po.context.common.enums.CommonEnum;

public enum TcpConnectorState implements CommonEnum {

    FAIL(-1,"连接失败",""),
    UN_CONNECTED(0,"未连接",""),
    CONNECTING(1,"正在连接",""),
    CONNECTED(2,"已连接",""),

    ;

    private final int code;
    private final String msg;
    private final String i18nKey;

    TcpConnectorState(final int code, final String msg, final String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }
    ;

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

