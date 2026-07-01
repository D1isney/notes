package com.po.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

/**
 * 角色和菜单关联信息 视图类
 */
@Schema(name = "角色和菜单关联信息 视图类", description = "角色和菜单关联信息 视图类")
public class SysRoleMenuVO extends BaseEntity {

    /**
     * 角色ID
     * 
     */
    @Schema(name = "roleId", description = "角色ID", type = "Long")
    private Long roleId;

    /**
     * 菜单ID
     * 
     */
    @Schema(name = "menuId", description = "菜单ID", type = "Long")
    private Long menuId;

    /**
     * 创建人
     * 
     */
    @Schema(name = "createId", description = "创建人", type = "Long")
    private Long createId;

    /**
     * 更新人
     * 
     */
    @Schema(name = "updateId", description = "更新人", type = "Long")
    private Long updateId;

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Long getMenuId() {
        return menuId;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    public Long getCreateId() {
        return createId;
    }

    public void setCreateId(Long createId) {
        this.createId = createId;
    }

    public Long getUpdateId() {
        return updateId;
    }

    public void setUpdateId(Long updateId) {
        this.updateId = updateId;
    }


    @Override
    public String toString() {
        return "SysRoleMenu{" +
                "roleId=roleId" +
                ", menuId=menuId" +
                ", createId=createId" +
                ", updateId=updateId" +
                '}';
    }
}