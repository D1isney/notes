package com.po.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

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
     * 角色状态（0 停用 1 正常）
     * @see 
     */
    @Schema(name = "roleStatus", description = "角色状态（0 停用 1 正常）", type = "Integer")
    private Integer roleStatus;

    /**
     * 创建者
     * 
     */
    @Schema(name = "createId", description = "创建者", type = "Long")
    private Long createId;

    /**
     * 更新者
     * 
     */
    @Schema(name = "updateId", description = "更新者", type = "Long")
    private Long updateId;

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
                ", createId=createId" +
                ", updateId=updateId" +
                ", remark=remark" +
                '}';
    }
}