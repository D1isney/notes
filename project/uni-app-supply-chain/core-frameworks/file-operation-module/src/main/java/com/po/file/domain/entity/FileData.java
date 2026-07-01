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
 * 文件数据 实体类
 */
@Schema(name = "文件数据实体类", description = "文件数据 实体类")
@TableName("file_data")
public class FileData extends BaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文件结构id
     * 
     */
    @Schema(name = "fileStructureId", description = "文件结构id", type = "String")
    private String fileStructureId;

    /**
     * 文件类型
     * 
     */
    @Schema(name = "fileClassifyName", description = "文件类型", type = "String")
    private String fileClassifyName;

    /**
     * 文件名字
     * 
     */
    @Schema(name = "fileName", description = "文件名字", type = "String")
    private String fileName;

    /**
     * 文件访问地址
     * 
     */
    @Schema(name = "fileUrl", description = "文件访问地址", type = "String")
    private String fileUrl;

    /**
     * 逻辑删除 0未删除1删除
     * @see LogicDeleteEnum
     */
    @JsonIgnore
    @TableField(fill = FieldFill.INSERT)
    @Schema(name = "isDelete", description = "逻辑删除 0未删除1删除", type = "Integer")
    private Integer isDelete;


    public String getFileStructureId() {
    return fileStructureId;
}

    public void setFileStructureId(String fileStructureId) {
    this.fileStructureId = fileStructureId;
}


    public String getFileClassifyName() {
    return fileClassifyName;
}

    public void setFileClassifyName(String fileClassifyName) {
    this.fileClassifyName = fileClassifyName;
}


    public String getFileName() {
    return fileName;
}

    public void setFileName(String fileName) {
    this.fileName = fileName;
}


    public String getFileUrl() {
    return fileUrl;
}

    public void setFileUrl(String fileUrl) {
    this.fileUrl = fileUrl;
}


    public Integer getIsDelete() {
    return isDelete;
}

    public void setIsDelete(Integer isDelete){
    this.isDelete = isDelete;
}


    @Override
    public String toString() {
        return "FileData{" +
                "fileStructureId=fileStructureId" +
                ", fileClassifyName=fileClassifyName" +
                ", fileName=fileName" +
                ", fileUrl=fileUrl" +
                ", isDelete=isDelete" +
            '}';
    }
}