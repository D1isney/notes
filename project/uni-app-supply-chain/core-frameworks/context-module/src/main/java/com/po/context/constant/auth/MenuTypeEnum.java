package com.po.context.constant.auth;

/**
 * 菜单类型的枚举。
 */
public enum MenuTypeEnum {
    /**
     * 目录类型。
     */
    CATALOGUE(0, "目录"),
    
    /**
     * 菜单类型。
     */
    MENU(1, "菜单"),
    
    /**
     * 按钮类型。
     */
    BUTTON(2, "按钮");

    /**
     * 类型的整数值。
     */
    private final Integer code;
    
    /**
     * 类型的描述。
     */
    private final String msg;

    MenuTypeEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}