package com.po.context.constant.auth;

import com.po.context.common.enums.CommonEnum;

public enum IdentityErrorEnum implements CommonEnum {

    USERNAME_CONTAIN_SPACE(1200,"用户名不能包含空字符串!","user.name.cannot.contain.empty.string"),

    USERNAME_LENGTH_ERROR(1201,"用户名长度不符合规则!","user.name.length.mismatch"),

    PASSWORD_LENGTH_ERROR(1202,"用户密码长度不符规则!","user.password.length.mismatch"),

    OLD_PASSWORD_IS_EMPTY(1203,"旧密码不能为空!","user.old.password.is.empty"),

    NEW_PASSWORD_IS_EMPTY(1204,"新密码不能为空!","user.new.password.is.empty"),

    OLD_PASSWORD_ERROR(1205,"旧密码错误!","user.old.password.error"),

    USERNAME_NOT_EMPTY(1206,"用户名不能为空!","user.name.cannot.empty"),

    PASSWORD_NOT_EMPTY(1207,"密码不能为空!","password.cannot.empty"),

    USERNAME_IS_HOLDER(1208,"用户名已被占用!","password.cannot.empty"),

    USERNAME_CANNOT_BE_CHANGE(1209,"不能修改用户名!","username.cannot.be.change"),

    ROLE_NAME_CANNOT_NULL(1210,"角色名称不能为空!","role.name.cannot.null"),

    ROLE_KEY_CANNOT_NULL(1211,"角色权限标识符不能为空!","role.key.cannot.null"),

    ROLE_KEY_IS_HOLDER(1213,"角色权限标识符已被占用!","role.key.is.holder"),

    MENU_NAME_NOT_NULL(1214,"权限名称不能为空!","menu.name.not.null"),

    MENU_PERMISSION_NOT_NULL(1215,"权限标识符不能为空!","menu.permission.not.null"),

    MENU_PATH_NOT_NULL(1216,"权限路径标识符不能为空!","menu.permission.not.null"),

    MENU_TYPE_NOT_NULL(1216,"权限类型不能为空!","menu.type.not.null"),

    MENU_IS_HOLDER(1217,"权限已经存在!","menu.is.holder"),

    ;

    /**
     * 错误代码。
     */
    private final int code;
    /**
     * 错误信息。
     */
    private final String msg;

    private final String i18nKey;
    /**
     * 构造方法，初始化错误代码和错误信息。
     *
     * @param code 错误代码。
     * @param msg 错误信息。
     */
    IdentityErrorEnum(int code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }

    /**
     * 获取错误代码。
     *
     * @return 返回错误代码。
     */
    @Override
    public Integer getCode() {
        return code;
    }

    /**
     * 获取错误信息。
     *
     * @return 返回错误信息。
     */
    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public String getI18nKey() {
        return i18nKey;
    }


}
