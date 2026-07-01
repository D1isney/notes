package com.po.domain.entity;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import com.baomidou.mybatisplus.annotation.FieldFill;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serial;
import java.util.Date;
import java.io.Serializable;

/**
 * 角色和菜单关联信息 实体类
 */
@Schema(name = "角色和菜单关联信息实体类", description = "角色和菜单关联信息 实体类")
@TableName("sys_role_menu")
public class SysRoleMenu extends BaseEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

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




    @Override
    public String toString() {
        return "SysRoleMenu{" +
                "roleId=" + roleId +
                ", menuId=" + menuId +
            '}';
    }
}