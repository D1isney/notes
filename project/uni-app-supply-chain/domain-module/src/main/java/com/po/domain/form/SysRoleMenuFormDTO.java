package com.po.domain.form;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * 角色和菜单关联信息 DTO类
 */
@Schema(description = "角色和菜单关联信息新增/编辑参数类")
public class SysRoleMenuFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 角色ID
     * 
     */
    @NotNull
    @Schema(name = "roleId", description = "角色ID", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long roleId;

    /**
     * 菜单ID
     * 
     */
    @NotNull
    @Schema(name = "menuId", description = "菜单ID", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long menuId;

    /**
     * 创建人
     * 
     */
    @NotNull
    @Schema(name = "createId", description = "创建人", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long createId;

    /**
     * 更新人
     * 
     */
    @NotNull
    @Schema(name = "updateId", description = "更新人", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long updateId;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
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



}