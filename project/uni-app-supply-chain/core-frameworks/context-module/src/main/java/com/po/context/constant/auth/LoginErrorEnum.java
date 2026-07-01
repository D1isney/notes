package com.po.context.constant.auth;

import com.po.context.common.enums.CommonEnum;

/**
 * 登录失败异常类型枚举类，用于定义登录过程中可能遇到的各种异常情况。
 *
 * <p>该枚举类实现了CommonEnum接口，提供了错误代码和错误信息的标准化表示。
 * 每种异常类型都有对应的错误代码和描述信息，方便在系统中进行异常处理和日志记录。</p>
 *
 * <p>枚举值包括用户相关的错误（如用户名或密码错误、手机号错误等），角色和权限相关的错误（如当前角色不存在、没有权限等），
 * 以及系统相关的错误（如不支持的登录方式、短信验证码策略不支持等）。</p>
 *
 */
public enum LoginErrorEnum implements CommonEnum {
    /**
     * 用户名或密码错误。
     */
    USER_NAME_OR_PASSWORD_ERROR(1001, "用户名或密码错误","the.username.or.password.is.incorrect"),
    /**
     * 手机号错误。
     */
    PHONE_NUMBER_ERROR(1002, "手机号错误","mobile.phone.number.error"),
    /**
     * 验证码异常。
     */
    CAPTCHA_ERROR(1003, "验证码异常","verification.code.exception"),
    /**
     * 密码已过期。
     */
    PASSWORD_EXPIRED_ERROR(1004, "密码已过期","password.has.expired"),
    /**
     * 账户已锁定。
     */
    ACCOUNT_LOCKED_ERROR(1005, "账户已锁定","account.locked"),
    /**
     * 账户已禁用。
     */
    ACCOUNT_DISABLED_ERROR(1006, "账户已禁用","account.disabled"),
    /**
     * 账户已过期。
     */
    ACCOUNT_EXPIRED_ERROR(1007, "账户已过期","account.expired"),
    /**
     * 账户不存在。
     */
    ACCOUNT_NOT_EXIST_ERROR(1008, "账户不存在","account.does.not.exist"),
    /**
     * 当前角色不存在。
     */
    CURRENT_ROLE_NOT_EXIST(1009, "当前角色不存在","the.current.role.does.not.exist"),
    /**
     * 当前角色没有权限。
     */
    CURRENT_ROLE_NOT_PERMISSION(1010, "当前角色没有权限","the.current.role.has.no.permission"),
    /**
     * 当前角色已被使用。
     */
    CURRENT_ROLE_HAS_USED(1011, "当前角色已被使用","the.current.role.is.in.use"),
    /**
     * 当前用户没有角色。
     */
    CURRENT_USER_NOT_ROLE(1012, "当前用户没有角色","the.current.user.has.no.role"),
    /**
     * 当前用户没有权限。
     */
    CURRENT_USER_NOT_PERMISSION(1013, "当前用户没有权限","the.current.user.has.no.permission"),
    /**
     * 当前菜单已被使用。
     */
    CURRENT_MENU_HAS_USED(1014, "当前菜单已被使用","the.current.menu.is.in.use"),
    /**
     * 当前角色已关联菜单。
     */
    CURRENT_ROLE_HAS_MENU(1015, "当前角色已关联菜单","the.menu.is.associated.with.the.current.role"),
    /**
     * 不支持的登录方式。
     */
    LOGIN_METHOD_UNSUPPORTED(1016, "登录方式错误!","login.mode.error"),
    /**
     * 短信验证码策略不支持。
     */
    SMS_STRATEGY_UNSUPPORTED(1017, "短信验证码策略不支持","the.sms.verification.code.policy.is.not.supported"),
    /**
     * 权限策略不支持。
     */
    AUTHORITY_UNSUPPORTED(1018, "权限策略不支持","the.permission.policy.is.not.supported"),

    USER_LOGIN_OUT(1019, "用户已退出登录!","user.logged.out"),

    USER_LOGIN_OUT_ERROR(1020, "退出登录错误!","user.logged.out.error"),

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
    LoginErrorEnum(int code, String msg, String i18nKey) {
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
