package com.po.context.constant.auth;

import com.po.context.common.enums.CommonEnum;

public enum OrganizationEnum implements CommonEnum {

    SYS_ORGANIZATION_NAME_IS_NULL(1400,"部门名称不能为空!","department.name.cannot.be.blank"),
    SYS_ORGANIZATION_NAME_ALREADY_PRESENT(1401,"部门名称已被占用!","department.name.is.already.occupied"),
    SYS_ORGANIZATION_PARENT_NOT_EXITS(1402,"上一级的部门不存在!","the.higher.level.department.does.not.exist"),

    ;

    private final int code;
    private final String msg;
    private final String i18nKey;

    OrganizationEnum(int code, String msg, String i18nKey) {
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
