package com.po.file.domain.dto.form;

import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 文件结构 DTO类
 */
@Schema(description = "文件结构新增/编辑参数类")
public class FileStructureFormDTO{



    /**
     * 操作状态(0上传1下载2转换3导出4写入5删除)
     *  @see
     */
    @NotNull
    @Schema(name = "operationType", description = "操作状态(0上传1下载2转换3导出4写入5删除)", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer operationType;

    /**
     * 操作的文件名字
     *
     */
    @NotBlank
    @Schema(name = "operationFileName", description = "操作的文件名字", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String operationFileName;

    /**
     * 转化后的文件名字
     *
     */
    @NotBlank
    @Schema(name = "convertFileName", description = "转化后的文件名字", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String convertFileName;

    /**
     * 涉及的文件路径
     *
     */
    @NotBlank
    @Schema(name = "involveFilePath", description = "涉及的文件路径", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String involveFilePath;

    /**
     * 操作状态0失败 1成功
     *  @see
     */
    @NotNull
    @Schema(name = "operationStatus", description = "操作状态0失败 1成功", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer operationStatus;

    /**
     * 操作信息
     *
     */
    @NotBlank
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


    @NotNull(message = "节点id不能为空",groups = {UpdateGroup.class})
    @Schema(name = "id", description = "主键id(新增时不传递，更新时传递)",type = "Long")
    private Long id;

    @NotNull(message = "父级节点id不能为空",groups = {AddGroup.class})
    @Schema(name = "parentId", description = "父级节点id,保存时传递",type = "String")
    private String parentId;

    @NotBlank(message = "节点名字不能为空",groups = {AddGroup.class, UpdateGroup.class})
    @Schema(name = "structureName", description = "节点名字保存时传递",type = "String")
    private String structureName;

    public @NotNull(message = "节点id不能为空", groups = {UpdateGroup.class}) Long getId() {
        return id;
    }

    public void setId(@NotNull(message = "节点id不能为空", groups = {UpdateGroup.class}) Long id) {
        this.id = id;
    }

    public @NotNull(message = "父级节点id不能为空", groups = {AddGroup.class}) String getParentId() {
        return parentId;
    }

    public void setParentId(@NotNull(message = "父级节点id不能为空", groups = {AddGroup.class}) String parentId) {
        this.parentId = parentId;
    }

    public @NotBlank(message = "节点名字不能为空", groups = {AddGroup.class, UpdateGroup.class}) String getStructureName() {
        return structureName;
    }

    public void setStructureName(@NotBlank(message = "节点名字不能为空", groups = {AddGroup.class, UpdateGroup.class}) String structureName) {
        this.structureName = structureName;
    }

    public Integer getOperationType() {
        return operationType;
    }

    public void setOperationType(Integer operationType) {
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

    public void setOperationStatus(Integer operationStatus) {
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
}