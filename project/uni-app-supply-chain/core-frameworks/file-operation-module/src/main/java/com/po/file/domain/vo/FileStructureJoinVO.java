package com.po.file.domain.vo;

import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 文件结构 视图类
 */
@Schema(name = "文件结构 视图类", description = "文件结构 视图类")
public class FileStructureJoinVO extends BaseEntity {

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