package com.po.context.common.enums;

public enum FileErrorEnum implements CommonEnum {
    /**
     * 任务执行期间发生异常，任务被抛弃
     */
    EXECUTE_ERROR(2000, "任务执行期间发生异常，任务被抛弃","an.exception.occurred.during.task.execution.and.the.task.was.abandoned"),

    /**
     * 文件不能为空
     */
    FILE_NOT_NULL(2001, "文件不能为空","the.file.cannot.be.empty"),

    /**
     * 转换失败
     */
    CONVERT_FAIL(2002, "转换失败","conversion.failure"),

    /**
     * 删除失败
     */
    DELETE_FAIL(2003, "删除失败","deletion.failure"),


    READ_FAIL(2004, "文件读取失败","file.read.failure"),

    DATA_IS_NULL(2005, "数据不存在!","data.does.not.exist"),

    ;
    private final Integer code;
    private final String msg;
    private final String i18nKey;

    FileErrorEnum(int code, String msg, String i18nKey) {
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