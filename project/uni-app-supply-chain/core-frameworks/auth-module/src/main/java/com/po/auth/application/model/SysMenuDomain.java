package com.po.auth.application.model;

import com.po.auth.domain.entity.SysMenu;
import com.po.context.domain.IDomain;

public interface SysMenuDomain extends IDomain<SysMenu> {

    boolean isUnique(SysMenu sysMenu);


}
