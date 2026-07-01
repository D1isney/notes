package com.po.auth.domain.vo;

import com.po.context.domain.entity.BaseEntity;
import com.po.context.common.enums.YesOrNoEnum;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 角色信息 视图类
 */
@Schema(name = "角色信息 视图类", description = "角色信息 视图类")
public class SysRoleVO extends BaseEntity {

    /**
     * 角色名称
     * 
     */
    @Schema(name = "roleName", description = "角色名称", type = "String")
    private String roleName;

    /**
     * 角色权限字符串
     * 
     */
    @Schema(name = "roleKey", description = "角色权限字符串", type = "String")
    private String roleKey;

    /**
     * 显示顺序
     * 
     */
    @Schema(name = "roleSort", description = "显示顺序", type = "Integer")
    private Integer roleSort;

    /**
     * 角色状态（0停用 1正常）
     * @see YesOrNoEnum
     */
    @Schema(name = "roleStatus", description = "角色状态（0停用 1正常）", type = "Integer")
    private Integer roleStatus;

    /**
     * 备注
     * 
     */
    @Schema(name = "remark", description = "备注", type = "String")
    private String remark;

    public String getRoleName() {
    return roleName;
}

    public void setRoleName(String roleName) {
    this.roleName = roleName;
}

    public String getRoleKey() {
    return roleKey;
}

    public void setRoleKey(String roleKey) {
    this.roleKey = roleKey;
}

    public Integer getRoleSort() {
    return roleSort;
}

    public void setRoleSort(Integer roleSort) {
    this.roleSort = roleSort;
}

    public Integer getRoleStatus() {
    return roleStatus;
}

    public void setRoleStatus(Integer roleStatus){
        this.roleStatus = roleStatus;
}

    public String getRemark() {
    return remark;
}

    public void setRemark(String remark) {
    this.remark = remark;
}


    @Override
    public String toString() {
        return "SysRole{" +
                "roleName=roleName" +
                ", roleKey=roleKey" +
                ", roleSort=roleSort" +
                ", roleStatus=roleStatus" +
                ", remark=remark" +
                '}';
    }
}