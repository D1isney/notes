package com.po.log.domain.dto.form;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * 操作日志记录 DTO类
 */
@Schema(description = "操作日志记录新增/编辑参数类")
public class RequestLogFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 模块名
     *
     */
    @NotBlank
    @Schema(name = "module", description = "模块名", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String module;

    /**
     * 标题
     *
     */
    @NotBlank
    @Schema(name = "title", description = "标题", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String title;

    /**
     * 业务类型（0请求获取数据 1新增/更新 2删除 3 授权 4导入 5导出 6强制退出）
     *  @see
     */
    @NotNull
    @Schema(name = "businessType", description = "业务类型（0请求获取数据 1新增/更新 2删除 3 授权 4导入 5导出 6强制退出）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer businessType;

    /**
     * 方法名称
     *
     */
    @NotBlank
    @Schema(name = "method", description = "方法名称", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String method;

    /**
     * 请求控制层
     *
     */
    @NotBlank
    @Schema(name = "requestController", description = "请求控制层", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String requestController;

    /**
     * 请求方式
     *
     */
    @NotBlank
    @Schema(name = "requestMethod", description = "请求方式", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String requestMethod;

    /**
     * 操作人员名字
     *
     */
    @NotBlank
    @Schema(name = "operatorName", description = "操作人员名字", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String operatorName;

    /**
     * 请求URL
     *
     */
    @NotBlank
    @Schema(name = "requestUrl", description = "请求URL", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String requestUrl;

    /**
     * 请求的ip地址
     *
     */
    @NotBlank
    @Schema(name = "operatorIp", description = "请求的ip地址", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String operatorIp;

    /**
     * 请求操作地点
     *
     */
    @NotBlank
    @Schema(name = "requestLocation", description = "请求操作地点", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String requestLocation;

    /**
     * 请求参数
     *
     */
    @NotBlank
    @Schema(name = "requestParam", description = "请求参数", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String requestParam;

    /**
     * 响应结果
     *
     */
    @NotBlank
    @Schema(name = "responseResult", description = "响应结果", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String responseResult;

    /**
     * 请求状态（0异常 1成功）
     *  @see
     */
    @NotNull
    @Schema(name = "requestStatus", description = "请求状态（0异常 1成功）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer requestStatus;

    /**
     * 错误消息
     *
     */
    @NotBlank
    @Schema(name = "errorMsg", description = "错误消息", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String errorMsg;

    /**
     * 操作时间
     *
     */
    @NotNull
    @Schema(name = "requestTime", description = "操作时间", type = "Date",requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss",iso = DateTimeFormat.ISO.DATE_TIME)
    private Date requestTime;

    /**
     * 消耗时间
     *
     */
    @NotNull
    @Schema(name = "costTime", description = "消耗时间", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long costTime;

    /**
     *
     *
     */
    @NotNull
    @Schema(name = "createId", description = "", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long createId;

    /**
     *
     *
     */
    @NotNull
    @Schema(name = "updateId", description = "", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long updateId;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getBusinessType() {
        return businessType;
    }

    public void setBusinessType(Integer businessType){
        this.businessType = businessType;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getRequestController() {
        return requestController;
    }

    public void setRequestController(String requestController) {
        this.requestController = requestController;
    }

    public String getRequestMethod() {
        return requestMethod;
    }

    public void setRequestMethod(String requestMethod) {
        this.requestMethod = requestMethod;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getRequestUrl() {
        return requestUrl;
    }

    public void setRequestUrl(String requestUrl) {
        this.requestUrl = requestUrl;
    }

    public String getOperatorIp() {
        return operatorIp;
    }

    public void setOperatorIp(String operatorIp) {
        this.operatorIp = operatorIp;
    }

    public String getRequestLocation() {
        return requestLocation;
    }

    public void setRequestLocation(String requestLocation) {
        this.requestLocation = requestLocation;
    }

    public String getRequestParam() {
        return requestParam;
    }

    public void setRequestParam(String requestParam) {
        this.requestParam = requestParam;
    }

    public String getResponseResult() {
        return responseResult;
    }

    public void setResponseResult(String responseResult) {
        this.responseResult = responseResult;
    }

    public Integer getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(Integer requestStatus){
        this.requestStatus = requestStatus;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    public Date getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(Date requestTime) {
        this.requestTime = requestTime;
    }

    public Long getCostTime() {
        return costTime;
    }

    public void setCostTime(Long costTime) {
        this.costTime = costTime;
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