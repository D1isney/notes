package com.po.auth.application.domain;

import cn.hutool.core.collection.CollUtil;
import com.po.auth.application.model.SysRoleDomain;
import com.po.auth.application.model.SysUserDomain;
import com.po.auth.application.model.SysUserRoleDomain;
import com.po.auth.domain.dto.query.SysUserRoleQueryDTO;
import com.po.auth.domain.dto.query.SysUserRoleQueryDTOBuilder;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.entity.SysUserRole;
import com.po.auth.repository.SysUserRoleRepository;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.AssertUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SysUserRoleDomainEntity implements SysUserRoleDomain {

    private final SysUserRoleRepository sysUserRoleRepository;
    private final SysUserDomain sysUserDomain;
    private final List<SysRoleDomain> sysRoleDomains;


    public SysUserRoleDomainEntity(SysUserRoleRepository sysUserRoleRepository, SysUserDomain sysUserDomain, List<SysRoleDomain> sysRoleDomain) {
        this.sysUserRoleRepository = sysUserRoleRepository;
        this.sysUserDomain = sysUserDomain;
        this.sysRoleDomains = sysRoleDomain;
    }


    @Override
    public void allocateRoles2User() {
        SysUser principal = sysUserDomain.getPrincipal();
        AssertUtil.isNull(principal, ResultEnum.ILLEGAL_DATA_ERROR);
        AssertUtil.isNull(principal.getId(), ResultEnum.ILLEGAL_DATA_ERROR);
        Long userId = principal.getId();
        SysUserRoleQueryDTO queryDTO = SysUserRoleQueryDTOBuilder.newBuild().userId(userId).unLimit().build();
        List<SysUserRole> oldOwnerRole = sysUserRoleRepository.limitList(queryDTO); //旧的已拥有的角色
        List<SysRole> roles = getRoles();
        List<Long> deleteIds = new ArrayList<>();
        List<Long> saveExclude = new ArrayList<>();
        Map<Long, SysRole> collect = roles.stream().collect(Collectors.toMap(SysRole::getId, Function.identity()));
        for (SysUserRole sysUserRole : oldOwnerRole) {
            if(!collect.containsKey(sysUserRole.getRoleId())) deleteIds.add(sysUserRole.getId());
            else saveExclude.add(sysUserRole.getRoleId()); //还存在说明不改变
        }
        sysUserRoleRepository.removeByIds(deleteIds);
        List<Long> roleIds = roles.stream().map(SysRole::getId).filter(roleId -> !saveExclude.contains(roleId)).toList();
        if(!roleIds.isEmpty()) {
            List<SysUserRole> list = new ArrayList<>();
            for (Long roleId : roleIds) {
                SysUserRole sysUserRole = new SysUserRole();
                sysUserRole.setRoleId(roleId);
                sysUserRole.setUserId(userId);
                list.add(sysUserRole);
            }
            sysUserRoleRepository.saveBatch(list);
        }
    }


    private List<SysRole> getRoles() {
        List<SysRole> roles = new ArrayList<>();
        if(!CollUtil.isEmpty(sysRoleDomains)) for (SysRoleDomain sysRoleDomain : sysRoleDomains) roles.add(sysRoleDomain.getPrincipal());
        return roles;
    }


}
