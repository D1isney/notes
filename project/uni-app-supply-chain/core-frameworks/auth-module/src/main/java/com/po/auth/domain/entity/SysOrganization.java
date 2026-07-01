package com.po.auth.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.po.auth.constant.SysOrganizationConstant;
import com.po.context.auth.Organization;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 *  实体类
 */
@Schema(name = "实体类", description = " 实体类")
@TableName("sys_organization")
public class SysOrganization extends BaseEntity implements Serializable, Organization {

    @Serial
    private static final long serialVersionUID = 1L;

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
     * 删除(0:删除,1:未删除)
     * @see com.po.context.common.enums.LogicDeleteEnum 
     */
    @JsonIgnore
    @TableField(fill = FieldFill.INSERT,value = "`delete`")
    @Schema(name = "delete", description = "删除(1:删除,0:未删除)", type = "Integer")
    private Integer delete;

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

    @TableField(exist = false)
    private Organization root;


    @TableField(exist = false)
    private List<Organization> children;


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


    public Integer getDelete() {
    return delete;
    }

    public void setDelete(Integer delete){
        this.delete = delete;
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
                ", isDelete=isDelete" +
                ", description=description" +
                ", createId=createId" +
                ", updateId=updateId" +
            '}';
    }

    @Override
    public Serializable id() {
        return getId();
    }

    @Override
    public Serializable parentId() {
        return parentId;
    }

    @Override
    public String name() {
        return getName();
    }

    @Override
    public String code() {
        return getCode();
    }

    @Override
    public Organization root() {
        return getRoot();
    }


    @Override
    public List<Organization> children() {
        return children;
    }

    @Override
    public Integer status() {
        return getStatus();
    }

    @Override
    public Integer delete() {
        return getDelete();
    }

    @Override
    public String description() {
        return getDescription();
    }

    @Override
    public boolean isRoot() {
        return SysOrganizationConstant.ROOT_ID.equals(getParentId());
    }

    public List<Organization> getChildren() {
        return children;
    }

    public void setChildren(List<Organization> children) {
        this.children = children;
    }

    public Organization getRoot() {
        return root;
    }

    public void setRoot(Organization root) {
        this.root = root;
    }
}