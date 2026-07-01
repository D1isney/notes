package com.po.context.auth;

public interface ElPermission {

    /**
     * 使用拥有该权限
     * @param permissions
     * @return
     */
    Boolean hasPermission(String... permissions);


}
