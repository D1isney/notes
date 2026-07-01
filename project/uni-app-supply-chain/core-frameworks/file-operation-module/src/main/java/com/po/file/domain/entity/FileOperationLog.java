package com.po.file.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.po.context.domain.entity.BaseEntity;
import com.po.context.common.enums.FileOperationTypeEnum;
import com.po.context.common.enums.YesOrNoEnum;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;

/**
 * 文件操作记录 实体类
 */
@Schema(name = "文件操作记录实体类", description = "文件操作记录 实体类")
@TableName("file_operation_log")
public class FileOperationLog extends BaseEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 操作状态(0上传1下载2转换3导出4写入5删除)
     * @see FileOperationTypeEnum
     */
    @Schema(name = "operationType", description = "操作状态(0上传1下载2转换3导出4写入5删除)", type = "Integer")
    private Integer operationType;

    /**
     * 操作的文件名字
     * 
     */
    @Schema(name = "operationFileName", description = "操作的文件名字", type = "String")
    private String operationFileName;

    /**
     * 转化后的文件名字
     * 
     */
    @Schema(name = "convertFileName", description = "转化后的文件名字", type = "String")
    private String convertFileName;

    /**
     * 涉及的文件路径
     * 
     */
    @Schema(name = "involveFilePath", description = "涉及的文件路径", type = "String")
    private String involveFilePath;

    /**
     * 操作状态0失败 1成功
     * @see YesOrNoEnum
     */
    @Schema(name = "operationStatus", description = "操作状态0失败 1成功", type = "Integer")
    private Integer operationStatus;

    /**
     * 操作信息
     * 
     */
    @Schema(name = "operationMsg", description = "操作信息", type = "String")
    private String operationMsg;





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


    @Override
    public String toString() {
        return "FileOperationLog{" +
                "operationType=operationType" +
                ", operationFileName=operationFileName" +
                ", convertFileName=convertFileName" +
                ", involveFilePath=involveFilePath" +
                ", operationStatus=operationStatus" +
                ", operationMsg=operationMsg" +
            '}';
    }
}