package com.po.auth.application.domain;

import com.po.auth.application.model.SysMenuDomain;
import com.po.auth.application.model.SysRoleDomain;
import com.po.auth.application.model.SysRoleMenuDomain;
import com.po.auth.domain.dto.query.SysRoleMenuQueryDTO;
import com.po.auth.domain.dto.query.SysRoleMenuQueryDTOBuilder;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.entity.SysRoleMenu;
import com.po.auth.repository.SysRoleMenuRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SysRoleMenuDomainEntity implements SysRoleMenuDomain {

    private SysRoleDomain sysRoleDomain;
    private List<SysMenuDomain> sysMenuDomainList;
    private final SysRoleMenuRepository sysRoleMenuRepository;

    public SysRoleMenuDomainEntity(SysRoleMenuRepository sysRoleMenuRepository) {
        this.sysRoleMenuRepository = sysRoleMenuRepository;
    }

    @Override
    public void assignPermission() {
        SysRole principal = sysRoleDomain.getPrincipal();
        Long id = principal.getId();
        SysRoleMenuQueryDTO queryDTO = SysRoleMenuQueryDTOBuilder.newBuild().roleId(id).unLimit().build();
        List<SysRoleMenu> sysRoleMenus = sysRoleMenuRepository.limitList(queryDTO); //当前所有的
        Map<Long, SysMenu> collect = sysMenuDomainList.stream().map(SysMenuDomain::getPrincipal).collect(Collectors.toMap(SysMenu::getId, Function.identity()));
        List<Long> delete = new ArrayList<>();
        List<Long> olds = new ArrayList<>();
        for (SysRoleMenu sysRoleMenu : sysRoleMenus) {
            //将没有用的菜单删除
            if(!collect.containsKey(sysRoleMenu.getMenuId())) delete.add(sysRoleMenu.getId());
            else olds.add(sysRoleMenu.getId()); //已经有的也剔除掉,不重复添加
        }
        sysRoleMenuRepository.removeBatchByIds(delete);
        List<Long> list = sysMenuDomainList.stream().map(SysMenuDomain::getPrincipal).map(SysMenu::getId).filter(sysMenuId -> !olds.contains(sysMenuId)).toList();
        if(!list.isEmpty()) {
            List<SysRoleMenu> save = new ArrayList<>();
            for (Long menuId : list) {
                SysRoleMenu sysRoleMenu = new SysRoleMenu();
                sysRoleMenu.setRoleId(id);
                sysRoleMenu.setMenuId(menuId);
                save.add(sysRoleMenu);
            }
            sysRoleMenuRepository.saveBatch(save);
        }
    }


    @Override
    public void allocate(SysRoleDomain sysRoleDomain, List<SysMenuDomain> sysMenuDomainList) {
        this.sysRoleDomain = sysRoleDomain;
        this.sysMenuDomainList = sysMenuDomainList;
    }
}
