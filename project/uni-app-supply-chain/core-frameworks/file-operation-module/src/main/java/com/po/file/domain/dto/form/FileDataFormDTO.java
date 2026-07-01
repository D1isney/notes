package com.po.file.domain.dto.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 文件数据 DTO类
 */
@Schema(description = "文件数据新增/编辑参数类")
public class FileDataFormDTO{


    /**
     * 文件结构id
     *
     */
    @NotBlank
    @Schema(name = "fileStructureId", description = "文件结构id", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String fileStructureId;

    /**
     * 文件类型
     *
     */
    @NotBlank
    @Schema(name = "fileClassifyName", description = "文件类型", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String fileClassifyName;

    /**
     * 文件名字
     *
     */
    @NotBlank
    @Schema(name = "fileName", description = "文件名字", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String fileName;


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


    /**
     * id
     */
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long id;


    /**
     * 文件访问地址
     * 
     */
    @Schema(name = "fileUrl", description = "文件访问地址", type = "String",requiredMode = Schema.RequiredMode.AUTO)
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }
}