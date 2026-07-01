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
 * 角色信息 实体类
 */
@Schema(name = "角色信息实体类", description = "角色信息 实体类")
@TableName("sys_role")
public class SysRole extends BaseEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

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
                "roleName=" + roleName +
                ", roleKey=" + roleKey +
                ", roleSort=" + roleSort +
                ", roleStatus=" + roleStatus +
                ", remark=" + remark +
            '}';
    }
}