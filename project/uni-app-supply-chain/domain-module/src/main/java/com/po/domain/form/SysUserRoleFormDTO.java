package com.po.domain.form;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * 用户和角色关联信息 DTO类
 */
@Schema(description = "用户和角色关联信息新增/编辑参数类")
public class SysUserRoleFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 用户ID
     * 
     */
    @NotNull
    @Schema(name = "userId", description = "用户ID", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long userId;

    /**
     * 角色ID
     * 
     */
    @NotNull
    @Schema(name = "roleId", description = "角色ID", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long roleId;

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
    public Long getUserId() {
    return userId;
}

    public void setUserId(Long userId) {
        this.userId = userId;
}

    public Long getRoleId() {
    return roleId;
}

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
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