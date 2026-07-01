package com.po.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

/**
 *  视图类
 */
@Schema(name = " 视图类", description = " 视图类")
public class SysOrganizationVO extends BaseEntity {

    /**
     * 部门名称
     * 
     */
    @Schema(name = "name", description = "部门名称", type = "String")
    private String name;

    /**
     * 部门编码
     * 
     */
    @Schema(name = "code", description = "部门编码", type = "String")
    private String code;

    /**
     * 父节点id,-1为最顶层节点
     * @see 
     */
    @Schema(name = "parentId", description = "父节点id,-1为最顶层节点", type = "Long")
    private Long parentId;

    /**
     * 状态(0:禁用,1:正常)
     * @see 
     */
    @Schema(name = "status", description = "状态(0:禁用,1:正常)", type = "Integer")
    private Integer status;

    /**
     * 描述
     * 
     */
    @Schema(name = "description", description = "描述", type = "String")
    private String description;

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


    @Override
    public String toString() {
        return "SysOrganization{" +
                "name=name" +
                ", code=code" +
                ", parentId=parentId" +
                ", status=status" +
                ", description=description" +
                ", createId=createId" +
                ", updateId=updateId" +
                '}';
    }
}