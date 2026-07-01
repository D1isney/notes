package com.po.file.domain.dto.form;

import com.po.context.common.enums.FileOperationTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

/**
 * 文件操作记录 DTO类
 */
@Schema(description = "文件操作记录新增/编辑参数类")
public class FileOperationLogFormDTO{

    /**
     * id
     */
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long id;

    /**
     * 操作状态(0上传1下载2转换3导出4写入5删除)
     *  @see FileOperationTypeEnum
     */
    @Schema(name = "operationType", description = "操作状态(0上传1下载2转换3导出4写入5删除)", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer operationType;

    /**
     * 操作的文件名字
     * 
     */
    @Schema(name = "operationFileName", description = "操作的文件名字", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String operationFileName;

    /**
     * 转化后的文件名字
     * 
     */
    @Schema(name = "convertFileName", description = "转化后的文件名字", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String convertFileName;

    /**
     * 涉及的文件路径
     * 
     */
    @Schema(name = "involveFilePath", description = "涉及的文件路径", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String involveFilePath;

    /**
     * 操作状态0失败 1成功
     *  @see 
     */
    @Schema(name = "operationStatus", description = "操作状态0失败 1成功", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer operationStatus;

    /**
     * 操作信息
     * 
     */
    @Schema(name = "operationMsg", description = "操作信息", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String operationMsg;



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

    private Date createTime;

    private Date updateTime;


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Integer getOperationType() {
    return operationType;
}

    public void setOperationType(Integer operationType){
        this.operationType = operationType;
}

    public String getOperationFileName() {
    return operationFileName;
}

    public void setOperationFileName(String operationFileName) {
        this.operationFileName = operationFileName;
}

    public String getConvertFileName() {
    return convertFileName;
}

    public void setConvertFileName(String convertFileName) {
        this.convertFileName = convertFileName;
}

    public String getInvolveFilePath() {
    return involveFilePath;
}

    public void setInvolveFilePath(String involveFilePath) {
        this.involveFilePath = involveFilePath;
}

    public Integer getOperationStatus() {
    return operationStatus;
}

    public void setOperationStatus(Integer operationStatus){
        this.operationStatus = operationStatus;
}

    public String getOperationMsg() {
    return operationMsg;
}

    public void setOperationMsg(String operationMsg) {
        this.operationMsg = operationMsg;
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

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}