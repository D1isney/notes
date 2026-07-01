package com.po.context.constant.auth;
/**
 * 权限类型枚举类，用于定义不同的权限认证模式。
 *
 * <p>该枚举类提供了三种权限认证模式：用户模式、基于角色的权限认证模式和基于RBAC的权限认证模式。
 * 每种模式都有对应的编码和描述信息，方便在系统中进行权限控制和管理。</p>
 *
 */
public enum AuthorityTypeEnum {
    /**
     * 仅用户模式，即无权限认证模式。
     *
     * <p>该模式下，用户无需进行权限认证即可访问系统资源。</p>
     */
    USER("user", "仅用户，即无权限认证模式"),
    /**
     * 基于用户-角色的权限认证模式。
     *
     * <p>该模式下，用户需要根据其角色进行权限认证，不同角色拥有不同的权限。</p>
     */
    ROLE("role", "基于用户-角色的权限认证模式"),
    /**
     * 基于RBAC的权限认证模式。
     *
     * <p>该模式下，用户需要根据其角色和权限进行认证，实现更细粒度的权限控制。</p>
     */
    AUTHORITY("authority", "基于RBAC的权限认证模式"),

    /**
     * 基于RBAC的权限认证模式。
     *
     */
    AUTHORITY_PATH("authorityPath", "基于访问路径的权限认证模式")

    ;

    /**
     * 权限认证模式的编码。
     */
    private final String code;
    /**
     * 权限认证模式的描述信息。
     */
    private final String msg;

    /**
     * 构造方法，初始化权限认证模式的编码和描述信息。
     *
     * @param code 权限认证模式的编码。
     * @param msg 权限认证模式的描述信息。
     */
    AuthorityTypeEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    /**
     * 获取权限认证模式的编码。
     *
     * @return 返回权限认证模式的编码。
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取权限认证模式的描述信息。
     *
     * @return 返回权限认证模式的描述信息。
     */
    public String getMsg() {
        return msg;
    }
}