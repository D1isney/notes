package com.po.context.common.exception;

import com.po.context.common.enums.AlgorithmErrorEnum;
import com.po.context.common.enums.CommonEnum;
import com.po.context.common.enums.ResultEnum;

import java.io.Serial;

/**
 * 自定义异常
 *
 */
public class RRException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 1352443288764724607L;

    private int code;//异常编码

    private String i18nKey;

    private String message;//异常消息

    private Object data;//异常数据

    private Object[] i18nArgs;//

    /**
     * 自定义异常消息处理
     * @param message 异常信息
     */
    public RRException(String message) {
        super();
        this.code = ResultEnum.REQUEST_ERROR.getCode();
        this.message = message;
    }


    /**
     * 自定义异常消息处理
     *
     * @param code 异常码
     * @param message 异常信息
     */
    public RRException(int code, String message) {
        super();
        this.code = code;
        this.message = message;
    }

    public RRException(int code, String i18nKey, String message, Object[] i18nArgs) {
        super();
        this.code = code;
        this.message = message;
        this.i18nKey = i18nKey;
        this.i18nArgs = i18nArgs;
    }

    /**
     * 自定义异常消息处理
     * @param code 异常码
     * @param message 异常信息
     * @param data 异常数据
     */
    public RRException(int code, String message, Object data) {
        super();
        this.code = code;
        this.message = message;
        this.data = data;
    }


    /**
     * 自定义异常消息处理
     * @param commonEnum 异常枚举值
     */
    public RRException(CommonEnum commonEnum) {
        super();
        this.code = commonEnum.getCode();
        this.message = commonEnum.getMsg();
        this.i18nKey = commonEnum.getI18nKey();
    }

    public RRException(CommonEnum commonEnum, Object[] i18nArgs) {
        super();
        this.code = commonEnum.getCode();
        this.message = commonEnum.getMsg();
        this.i18nKey = commonEnum.getI18nKey();
        this.i18nArgs = i18nArgs;
    }

    /**
     * 自定义异常消息处理
     *
     * @param commonEnum 异常枚举值
     * @param data 异常数据
     */
    public RRException(CommonEnum commonEnum, Object data, Object[] i18nArgs) {
        super();
        this.code = commonEnum.getCode();
        this.message = commonEnum.getMsg();
        this.i18nKey = commonEnum.getI18nKey();
        this.data = data;
        this.i18nArgs = i18nArgs;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getI18nKey() {
        return i18nKey;
    }

    public Object[] getI18nArgs() {
        return i18nArgs;
    }
}
