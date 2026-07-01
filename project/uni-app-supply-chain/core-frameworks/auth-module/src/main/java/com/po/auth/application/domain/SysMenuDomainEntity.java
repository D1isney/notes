package com.po.auth.application.domain;

import cn.hutool.core.util.StrUtil;
import com.po.auth.application.model.SysMenuDomain;
import com.po.auth.constant.SysMenuConstant;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.repository.SysMenuRepository;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.enums.YesOrNoEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.constant.NumberConstant;
import com.po.context.constant.auth.AuthorityTypeEnum;
import com.po.context.constant.auth.IdentityErrorEnum;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SysMenuDomainEntity implements SysMenuDomain {

    private final SysMenu sysMenu;

    private final AuthorityTypeEnum authorityTypeEnum;

    private final SysMenuRepository sysMenuRepository;

    public SysMenuDomainEntity(SysMenu sysMenu, AuthorityTypeEnum authorityTypeEnum, SysMenuRepository sysMenuRepository) {
        this.sysMenu = sysMenu;
        this.authorityTypeEnum = authorityTypeEnum;
        this.sysMenuRepository = sysMenuRepository;
    }

    @Override
    public SysMenu getPrincipal() {
        return sysMenu;
    }

    @Override
    public void verifyDataIntegrity(SysMenu sysMenu) {
        AssertUtil.isNull(sysMenu, ResultEnum.ILLEGAL_DATA_ERROR);
        if(useAuthority()){
            AssertUtil.isTrue(Objects.nonNull(sysMenu.getId()) && Objects.isNull(sysMenu.getParentId()),ResultEnum.ILLEGAL_DATA_ERROR);
            AssertUtil.isTrue(StrUtil.isEmpty(sysMenu.getMenuName()) || sysMenu.getMenuName().isBlank(), IdentityErrorEnum.MENU_NAME_NOT_NULL);

            if(Objects.isNull(sysMenu.getParentId())) sysMenu.setParentId(SysMenuConstant.ROOT_PARENT_ID);
            if(AuthorityTypeEnum.AUTHORITY == authorityTypeEnum) AssertUtil.isTrue(StrUtil.isEmpty(sysMenu.getMenuPermission()) || sysMenu.getMenuPermission().isBlank(), IdentityErrorEnum.MENU_PERMISSION_NOT_NULL);
            else AssertUtil.isTrue(StrUtil.isEmpty(sysMenu.getPath()) || sysMenu.getPath().isBlank(), IdentityErrorEnum.MENU_PATH_NOT_NULL);

            if(Objects.isNull(sysMenu.getId())){
                if(Objects.isNull(sysMenu.getOrderNum())) sysMenu.setOrderNum(NumberConstant.ZERO_INTEGER);
                if(Objects.isNull(sysMenu.getMenuStatus())) sysMenu.setMenuStatus(YesOrNoEnum.YES.getCode());
            }
            AssertUtil.isNull(Objects.isNull(sysMenu.getMenuType()), ResultEnum.ILLEGAL_DATA_ERROR);
            AssertUtil.isFalse(isUnique(sysMenu), IdentityErrorEnum.MENU_IS_HOLDER);
        }
    }

    @Override
    public boolean persist() {
        if(useAuthority()){
            verifyDataIntegrity(sysMenu);
            if(Objects.isNull(sysMenu.getId())) return sysMenuRepository.save(sysMenu);
            return sysMenuRepository.updateById(sysMenu);
        }
        return false;
    }

    @Override
    public boolean isUnique() {
        return isUnique(sysMenu);
    }

    @Override
    public boolean isUnique(SysMenu sysMenu) {
        List<SysMenu> list = new ArrayList<>();
        if(AuthorityTypeEnum.AUTHORITY == authorityTypeEnum){
            list = sysMenuRepository.lambdaQuery()
                    .and(query ->
                            query.eq(SysMenu::getMenuPermission, sysMenu.getMenuPermission())
                                    .or(q -> q.eq(SysMenu::getParentId, sysMenu.getParentId())
                                            .eq(SysMenu::getMenuName, sysMenu.getMenuName())
                                    ))
                    .list();
        }else if(AuthorityTypeEnum.AUTHORITY_PATH == authorityTypeEnum){
            list = sysMenuRepository.lambdaQuery()
                    .and(query ->
                            query.eq(SysMenu::getPath, sysMenu.getPath())
                                    .or(q -> q.eq(SysMenu::getParentId, sysMenu.getParentId())
                                            .eq(SysMenu::getMenuName, sysMenu.getMenuName())
                                    ))
                    .list();
        }
        return list.isEmpty()  || (list.size() == NumberConstant.ONE_INTEGER && Objects.nonNull(sysMenu.getId()) && Objects.equals(sysMenu.getId(), list.get(0).getId()));
    }

    private boolean useAuthority() {
       return AuthorityTypeEnum.AUTHORITY == authorityTypeEnum || AuthorityTypeEnum.AUTHORITY_PATH == authorityTypeEnum;
    }

}
