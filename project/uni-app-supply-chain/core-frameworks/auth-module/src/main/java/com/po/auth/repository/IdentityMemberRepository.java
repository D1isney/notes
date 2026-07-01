package com.po.auth.repository;

import com.po.auth.domain.entity.SysOrganization;
import com.po.context.auth.IdentifyMember;
import com.po.context.auth.Organization;
import com.po.context.thread.IdentityContext;

import java.io.Serializable;
import java.util.Objects;

public class IdentityMemberRepository extends AbstractIdentityMemberRepository{

    private SysOrganizationRepository organizationRepository;

    private SysUserRepository sysUserRepository;

    public IdentityMemberRepository(SysOrganizationRepository organizationRepository,SysUserRepository sysUserRepository) {
        this.organizationRepository = organizationRepository;
        this.sysUserRepository = sysUserRepository;
    }

    @Override
    public IdentifyMember getByIdentify(Serializable identify) {
        return sysUserRepository.getById(identify);
    }

    @Override
    public Organization curOrganization() {
        Organization organization = IdentityContext.getOrganization();
        if(Objects.nonNull(organization)) return organization;
        Serializable serializable = curMember().organizationId();
        SysOrganization sysOrganization = organizationRepository.buildOrganization(serializable);
        IdentityContext.setOrganization(sysOrganization);
        return sysOrganization;
    }

}
