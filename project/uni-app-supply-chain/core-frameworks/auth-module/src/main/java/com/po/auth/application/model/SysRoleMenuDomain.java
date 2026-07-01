package com.po.auth.application.model;

import java.util.List;

public interface SysRoleMenuDomain {

    void assignPermission();

    void allocate(SysRoleDomain sysRoleDomain, List<SysMenuDomain> sysMenuDomainList);

}
