package com.po.context.constant.auth;

import com.po.context.common.enums.CommonEnum;

public enum OrganizationStatusEnum implements CommonEnum {

    ENABLE(1,"正常","normal"),
    DISABLE(0,"禁用","forbidden"),
    ;

    private final int code;
    private final String msg;
    private final String i18nKey;

    OrganizationStatusEnum(int code, String msg, String i18nKey) {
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
