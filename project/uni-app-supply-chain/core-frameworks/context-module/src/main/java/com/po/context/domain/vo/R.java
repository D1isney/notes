package com.po.context.domain.vo;


import com.po.context.common.enums.CommonEnum;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.SpringContextProvider;
import com.po.context.i18n.I18nUtils;
import com.po.context.thread.IdentityContext;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.context.MessageSource;

import java.io.Serial;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * 通用返回类
 *
 */
public class R<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 返回成功失败标示
     */
    @Schema(description = "返回成功失败标示")
    private Integer code;

    /**
     * 返回成功失败信息
     */
    @Schema(description = "返回成功失败信息")
    private String message;

    /**
     * 返回成功失败附加数据
     */
    @Schema(description = "返回成功失败附加数据")
    private T data;

    /**
     *
     */
    @Schema(description = "其他的附加数据")
    private final Map<String,Object> and = new LinkedHashMap<>();

    public R() {
    }

    public R(Integer code) {
        super();
        this.code = code;
    }

    public R(Integer code, String msg) {
        super();
        this.code = code;
        this.message = msg;
    }

    public R(Integer code, String msg, T data) {
        super();
        this.code = code;
        this.message = msg;
        this.data = data;
    }


    public static <T> R<T> ok() {

        return new R<>(ResultEnum.REQUEST_SUCCESS.getCode(), I18nUtils.getMessage(ResultEnum.REQUEST_SUCCESS));
    }

    public static <T> R<T> ok(T data) {
        return new R<>(ResultEnum.REQUEST_SUCCESS.getCode(), I18nUtils.getMessage(ResultEnum.REQUEST_SUCCESS),data);
    }

    public static <T> R<T> ok(CommonEnum commonEnum)
    {
        return new R<>(commonEnum.getCode(), commonEnum.getMsg());
    }

    public static <T> R<T> ok(String msg, T data) {
        return new R<>(ResultEnum.REQUEST_SUCCESS.getCode(), msg,data);
    }

    public static <T> R<T> ok(CommonEnum commonEnum, T data) {
        return new R<>(commonEnum.getCode(), I18nUtils.getMessage(commonEnum),data);
    }


    public static <T> R<T> error() {
        return new R<>(ResultEnum.REQUEST_ERROR.getCode(), I18nUtils.getMessage(ResultEnum.REQUEST_ERROR));
    }

    public static <T> R<T> error(String msg) {
        return new R<>(ResultEnum.REQUEST_ERROR.getCode(), msg);
    }

    public static <T> R<T> error(Integer code , String msg) {
        return new R<>(code, msg);
    }

    public static <T> R<T> error(CommonEnum commonEnum) {

        return new R<>(commonEnum.getCode(), I18nUtils.getMessage(commonEnum));
    }


    public static <T> R<T> error(Integer code , String msg, T data) {
        return new R<>(code, msg, data);
    }

    public static <T> R<T> error(String msg, T data) {
        return new R<>(ResultEnum.REQUEST_ERROR.getCode(), msg, data);
    }

    public static <T> R<T> error(CommonEnum commonEnum, T data) {
        return new R<>(commonEnum.getCode(), I18nUtils.getMessage(commonEnum), data);
    }


    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public R<T> and(String key , Object value) {
        and.put(key, value);
        return this;
    }


}