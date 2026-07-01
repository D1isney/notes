package com.po.domain.form;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 *  DTO类
 */
@Schema(description = "新增/编辑参数类")
public class SysOrganizationFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 部门名称
     * 
     */
    @NotBlank
    @Schema(name = "name", description = "部门名称", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String name;

    /**
     * 部门编码
     * 
     */
    @NotBlank
    @Schema(name = "code", description = "部门编码", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String code;

    /**
     * 父节点id,-1为最顶层节点
     *  @see 
     */
    @NotNull
    @Schema(name = "parentId", description = "父节点id,-1为最顶层节点", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long parentId;

    /**
     * 状态(0:禁用,1:正常)
     *  @see 
     */
    @NotNull
    @Schema(name = "status", description = "状态(0:禁用,1:正常)", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer status;

    /**
     * 描述
     * 
     */
    @NotBlank
    @Schema(name = "description", description = "描述", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String description;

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
    public String getName() {
    return name;
}

    public void setName(String name) {
        this.name = name;
}

    public String getCode() {
    return code;
}

    public void setCode(String code) {
        this.code = code;
}

    public Long getParentId() {
    return parentId;
}

    public void setParentId(Long parentId) {
        this.parentId = parentId;
}

    public Integer getStatus() {
    return status;
}

    public void setStatus(Integer status) {
        this.status = status;
}

    public String getDescription() {
    return description;
}

    public void setDescription(String description) {
        this.description = description;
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