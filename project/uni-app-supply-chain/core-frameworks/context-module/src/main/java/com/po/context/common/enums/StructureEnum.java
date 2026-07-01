package com.po.context.common.enums;

public enum StructureEnum {

    FILE_STRUCTURE(0,"文件结构"),
    FILE(1,"文件")
    ;

    final Integer code;
    final String desc;

    StructureEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
