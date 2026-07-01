package com.po.context.common.enums.exec.event;

import com.po.context.common.enums.CommonEnum;

public enum ExecutorEventTypeEnum implements CommonEnum {

    ON_EVENT(0,"事件广播","event.broadcast"),
    ON_APPLICATION_START(1,"启动上下文","start.context"),
    ON_APPLICATION_STOP(2,"关闭上下文","close.context"),
    ON_IN_QUEUE(3,"任务入队","task.enqueue"),
    ON_START(4,"任务开始执行","mission.initiated"),
    ON_COMPLETE(5,"任务执行完成","mission.accomplished"),
    ON_FAIL(6,"任务执行失败","mission.failure")
    ;

    private final int code;
    private final String msg;
    private final String i18nKey;

    ExecutorEventTypeEnum(int code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public String getI18nKey() {
        return i18nKey;
    }
}
