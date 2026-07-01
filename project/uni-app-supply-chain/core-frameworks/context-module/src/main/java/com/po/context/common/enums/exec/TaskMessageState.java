package com.po.context.common.enums.exec;

import com.po.context.common.enums.CommonEnum;

public enum TaskMessageState implements CommonEnum {

    INIT(0,"初始化","initialize"),
    IN_QUEUE(1,"队列中","in.the.queue"),
    EXECUTING(2,"执行中","in.execution"),
    SUCCESS(3,"执行成功","executes.successfully"),
    FAIL(4,"执行失败","execution.failed")
    ;

    private final int code;
    private final String message;
    private final String i18nKey;

    TaskMessageState(Integer code,String message,String i18nKey) {
        this.code = code;
        this.message = message;
        this.i18nKey = i18nKey;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return message;
    }

    public String getI18nKey() {
        return i18nKey;
    }
}
