package com.po.auth.application.domain;

import com.po.auth.application.model.SysRoleDomain;
import com.po.auth.application.model.SysUserDomain;
import com.po.auth.domain.dto.query.SysRoleQueryDTO;
import com.po.auth.domain.dto.query.SysRoleQueryDTOBuilder;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.repository.SysRoleRepository;
import com.po.auth.repository.SysUserRoleRepository;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.enums.YesOrNoEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.constant.NumberConstant;
import com.po.context.constant.auth.IdentityErrorEnum;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class SysRoleDomainEntity implements SysRoleDomain {

    private final SysRole sysRole;

    private final SysRoleRepository sysRoleRepository;

    public SysRoleDomainEntity(SysRole sysRole,SysRoleRepository sysRoleRepository) {
        this.sysRole = sysRole;
        this.sysRoleRepository = sysRoleRepository;
    }

    @Override
    public SysRole getPrincipal() {
        return sysRole;
    }


    @Override
    public void verifyDataIntegrity(SysRole sysRole) {
        AssertUtil.isNull(sysRole, ResultEnum.ILLEGAL_DATA_ERROR);
        if(Objects.isNull(sysRole.getRoleName()) || sysRole.getRoleName().isEmpty() || sysRole.getRoleName().isBlank()) throw new RRException(IdentityErrorEnum.ROLE_NAME_CANNOT_NULL);
        if(Objects.isNull(sysRole.getRoleKey()) || sysRole.getRoleKey().isEmpty() || sysRole.getRoleKey().isBlank()) throw new RRException(IdentityErrorEnum.ROLE_KEY_CANNOT_NULL);
        SysRoleQueryDTO roleQueryDTO = SysRoleQueryDTOBuilder.newBuild().roleKeyEq(sysRole.getRoleKey()).build();
        List<SysRole> olds = sysRoleRepository.limitList(roleQueryDTO);
        if((Objects.isNull(sysRole.getId()) && !olds.isEmpty()) || (!Objects.isNull(sysRole.getId()) && !olds.isEmpty() && !olds.get(0).getId().equals(sysRole.getId()))) throw new RRException(IdentityErrorEnum.ROLE_KEY_IS_HOLDER);
        if(Objects.isNull(sysRole.getId())){
            if(Objects.isNull(sysRole.getRoleSort())) sysRole.setRoleSort(NumberConstant.ZERO_INTEGER);
            if(Objects.isNull(sysRole.getRoleStatus())) sysRole.setRoleStatus(YesOrNoEnum.YES.getCode());
        }
    }



    @Override
    public boolean persist() {
        verifyDataIntegrity(sysRole);
        if(Objects.isNull(sysRole.getId())) return sysRoleRepository.save(sysRole);
        return sysRoleRepository.updateById(sysRole);
    }

    @Override
    public boolean isUnique() {
        return false;
    }


}
