package com.po.domain.form;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * 角色信息 DTO类
 */
@Schema(description = "角色信息新增/编辑参数类")
public class SysRoleFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 角色名称
     * 
     */
    @NotBlank
    @Schema(name = "roleName", description = "角色名称", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String roleName;

    /**
     * 角色权限字符串
     * 
     */
    @NotBlank
    @Schema(name = "roleKey", description = "角色权限字符串", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String roleKey;

    /**
     * 显示顺序
     * 
     */
    @NotNull
    @Schema(name = "roleSort", description = "显示顺序", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer roleSort;

    /**
     * 角色状态（0 停用 1 正常）
     *  @see 
     */
    @NotNull
    @Schema(name = "roleStatus", description = "角色状态（0 停用 1 正常）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer roleStatus;

    /**
     * 创建者
     * 
     */
    @NotNull
    @Schema(name = "createId", description = "创建者", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long createId;

    /**
     * 更新者
     * 
     */
    @NotNull
    @Schema(name = "updateId", description = "更新者", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long updateId;

    /**
     * 备注
     * 
     */
    @NotBlank
    @Schema(name = "remark", description = "备注", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String remark;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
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



}