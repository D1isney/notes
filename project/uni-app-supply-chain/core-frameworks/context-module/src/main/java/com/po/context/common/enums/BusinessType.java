package com.po.context.common.enums;

/**
 * 业务操作类型
 *
 * @author ruoyi
 */
public enum BusinessType {
    /**
     * 请求获取数据
     */
    GET_DATA(0, "请求获取数据"),

    /**
     * 新增/更新
     */
    INSERT_OR_UPDATE(1, "新增/更新"),

    /**
     * 删除
     */
    DELETE(2, "删除"),

    /**
     * 授权
     */
    GRANT(3, "授权"),

    /**
     * 导出
     */
    EXPORT(4, "导出"),

    /**
     * 导入
     */
    IMPORT(5, "导入"),

    /**
     * 强退
     */
    FORCE(6, "强退"),


    ;

    private final int code;
    private final String desc;

    BusinessType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}