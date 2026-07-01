package com.po.auth.application.model;

import com.po.auth.domain.entity.SysOrganization;
import com.po.context.domain.IDomain;

import java.util.List;

public interface SysOrganizationDomain extends IDomain<SysOrganization> {

    List<SysOrganization> flat();

    void allocate4User(SysUserDomain sysUserDomain);

}
