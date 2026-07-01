package com.po.file.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.po.context.domain.entity.BaseEntity;
import com.po.context.common.enums.LogicDeleteEnum;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;

/**
 * 文件结构 实体类
 */
@Schema(name = "文件结构实体类", description = "文件结构 实体类")
@TableName("file_structure")
public class FileStructure extends BaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唯一id
     * 
     */
    @Schema(name = "uniqueId", description = "唯一id", type = "String")
    private String uniqueId;

    /**
     * 父级id(绑定unique_id)
     * 
     */
    @Schema(name = "parentId", description = "父级id(绑定unique_id)", type = "String")
    private String parentId;

    /**
     * 结构名字
     * 
     */
    @Schema(name = "structureName", description = "结构名字", type = "String")
    private String structureName;

    /**
     * 左子树
     * 
     */
    @Schema(name = "leftValue", description = "左子树", type = "Integer")
    private Integer leftValue;

    /**
     * 右子树
     * 
     */
    @Schema(name = "rightValue", description = "右子树", type = "Integer")
    private Integer rightValue;

    /**
     * 逻辑删除 0未删除1删除
     * @see LogicDeleteEnum
     */
    @JsonIgnore
    @TableField(fill = FieldFill.INSERT)
    @Schema(name = "isDelete", description = "逻辑删除 0未删除1删除", type = "Integer")
    private Integer isDelete;


    public String getUniqueId() {
    return uniqueId;
}

    public void setUniqueId(String uniqueId) {
    this.uniqueId = uniqueId;
}


    public String getParentId() {
    return parentId;
}

    public void setParentId(String parentId) {
    this.parentId = parentId;
}


    public String getStructureName() {
    return structureName;
}

    public void setStructureName(String structureName) {
    this.structureName = structureName;
}


    public Integer getLeftValue() {
    return leftValue;
}

    public void setLeftValue(Integer leftValue) {
    this.leftValue = leftValue;
}


    public Integer getRightValue() {
    return rightValue;
}

    public void setRightValue(Integer rightValue) {
    this.rightValue = rightValue;
}


    public Integer getIsDelete() {
    return isDelete;
}

    public void setIsDelete(Integer isDelete){
    this.isDelete = isDelete;
}


    @Override
    public String toString() {
        return "FileStructure{" +
                "uniqueId=uniqueId" +
                ", parentId=parentId" +
                ", structureName=structureName" +
                ", leftValue=leftValue" +
                ", rightValue=rightValue" +
                ", isDelete=isDelete" +
            '}';
    }
}