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
 *  实体类
 */
@Schema(name = "实体类", description = " 实体类")
@TableName("sys_organization")
public class SysOrganization extends BaseEntity implements Serializable {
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
     * 描述
     * 
     */
    @Schema(name = "description", description = "描述", type = "String")
    private String description;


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




    @Override
    public String toString() {
        return "SysOrganization{" +
                "name=" + name +
                ", code=" + code +
                ", parentId=" + parentId +
                ", status=" + status +
                ", description=" + description +
            '}';
    }
}