package com.po.context.common.enums;

public enum FileOperationTypeEnum {
    /**
     * 上传
     */
    UPLOAD(0, "上传文件"),
    /**
     * 下载
     */
    DOWNLOAD(1, "下载文件"),
    /**
     * 转换
     */
    CONVERT(2, "转换文件"),
    /**
     * 导出
     */
    EXPORT(3, "导出文件"),
    /**
     * 写入
     */
    WRITE(4, "写入文件"),
    /**
     * 删除
     */
    DELETE(5, "删除文件");

    private final int code;
    private final String msg;

    FileOperationTypeEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}