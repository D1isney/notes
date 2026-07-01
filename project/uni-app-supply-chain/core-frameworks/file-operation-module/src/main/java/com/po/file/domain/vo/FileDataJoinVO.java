package com.po.file.domain.vo;

import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 文件数据 视图类
 */
@Schema(name = "文件数据 视图类", description = "文件数据 视图类")
public class FileDataJoinVO extends BaseEntity {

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