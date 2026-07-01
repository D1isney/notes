package com.po.context.constant.cache;

import com.po.context.common.enums.CommonEnum;

/**
 * 枚举类，表示限流策略中的错误类型。
 */
public enum RateLimitErrorType implements CommonEnum {
    /**
     * 请求次数超过限制。
     */
    QUOTA_EXCEEDED(2001, "请求次数超过限制",""),


    /**
     * 服务不可用。
     */
    SERVICE_UNAVAILABLE(2002, "服务不可用，请稍后再试",""),
    ;

    /**
     * 错误代码。
     */
    private final Integer code;

    /**
     * 错误描述。
     */
    private final String msg;

    private final String i18nKey;

    /**
     * 构造函数。
     *
     * @param code 错误代码
     * @param msg 错误描述
     */
    RateLimitErrorType(int code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }

    /**
     * 获取错误代码。
     *
     * @return 错误代码
     */
    @Override
    public Integer getCode() {
        return code;
    }

    /**
     * 获取错误描述。
     *
     * @return 错误描述
     */
    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public String getI18nKey() {
        return i18nKey;
    }

}