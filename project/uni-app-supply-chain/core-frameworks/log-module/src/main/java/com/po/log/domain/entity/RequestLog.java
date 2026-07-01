package com.po.log.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.po.context.domain.entity.BaseEntity;
import com.po.context.common.enums.BusinessType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 操作日志记录 实体类
 */
@Schema(name = "操作日志记录实体类", description = "操作日志记录 实体类")
@TableName("request_log")
public class RequestLog extends BaseEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 模块标题
     */
    @Schema(name = "module", description = "模块", type = "String")
    private String module;


    /**
     * 模块标题
     */
    @Schema(name = "title", description = "模块标题", type = "String")
    private String title;

    /**
     * 业务类型（0请求获取数据 1新增/更新 2删除 3 授权 4导入 5导出 6强制退出）
     *
     * @see BusinessType
     */
    @Schema(name = "businessType", description = "业务类型（0请求获取数据 1新增/更新 2删除 3 授权 4导入 5导出 6强制退出）", type = "Integer")
    private Integer businessType;

    /**
     * 方法名称
     */
    @Schema(name = "method", description = "方法名称", type = "String")
    private String method;

    /**
     * 请求控制层
     */
    @Schema(name = "requestController", description = "请求控制层", type = "String")
    private String requestController;

    /**
     * 请求方式
     */
    @Schema(name = "requestMethod", description = "请求方式", type = "String")
    private String requestMethod;

    /**
     * 操作人员名字
     */
    @Schema(name = "operatorName", description = "操作人员名字", type = "String")
    private String operatorName;

    /**
     * 请求URL
     */
    @Schema(name = "requestUrl", description = "请求URL", type = "String")
    private String requestUrl;

    /**
     * 请求的ip地址
     */
    @Schema(name = "operatorIp", description = "请求的ip地址", type = "String")
    private String operatorIp;

    /**
     * 请求操作地点
     */
    @Schema(name = "requestLocation", description = "请求操作地点", type = "String")
    private String requestLocation;

    /**
     * 请求参数
     */
    @Schema(name = "requestParam", description = "请求参数", type = "String")
    private String requestParam;

    /**
     * 响应结果
     */
    @Schema(name = "responseResult", description = "响应结果", type = "String")
    private String responseResult;

    /**
     * 请求状态（0正常 1异常）
     *
     * @see
     */
    @Schema(name = "requestStatus", description = "请求状态（0正常 1异常）", type = "Integer")
    private Integer requestStatus;

    /**
     * 错误消息
     */
    @Schema(name = "errorMsg", description = "错误消息", type = "String")
    private String errorMsg;

    /**
     * 操作时间
     */
    @Schema(name = "requestTime", description = "操作时间", type = "Date")
    private Date requestTime;

    /**
     * 消耗时间
     */
    @Schema(name = "costTime", description = "消耗时间", type = "Long")
    private Long costTime;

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

    public void setBusinessType(Integer businessType) {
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

    public void setRequestStatus(Integer requestStatus) {
        this.requestStatus = requestStatus;
    }


    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }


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


    @Override
    public String toString() {
        return "RequestLog{" +
                "title=title" +
                ", businessType=businessType" +
                ", method=method" +
                ", requestController=requestController" +
                ", requestMethod=requestMethod" +
                ", operatorName=operatorName" +
                ", requestUrl=requestUrl" +
                ", operatorIp=operatorIp" +
                ", requestLocation=requestLocation" +
                ", requestParam=requestParam" +
                ", responseResult=responseResult" +
                ", requestStatus=requestStatus" +
                ", errorMsg=errorMsg" +
                ", requestTime=requestTime" +
                ", costTime=costTime" +
                '}';
    }
}