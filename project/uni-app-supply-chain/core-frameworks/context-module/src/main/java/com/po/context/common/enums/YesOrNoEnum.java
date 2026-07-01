package com.po.context.common.enums;


/**
 * 通用的0/1状态枚举，用于表示是/否、真/假等二元状态。
 * <p>
 * 该枚举提供了两种状态：否（NO）和是（YES），分别对应代码0和1。
 * 每种状态都有一个对应的描述。
 * </p>
 * <p>
 * 这种枚举类型常用于数据库字段的枚举，如启用/禁用、男/女、是/否等。
 * </p>
 */
public enum YesOrNoEnum {

    /**
     * 否。
     * <p>
     * 代码为0，表示否定的状态。
     * </p>
     */
    NO(0, "否"),

    /**
     * 是。
     * <p>
     * 代码为1，表示肯定的状态。
     * </p>
     */
    YES(1, "是");

    /**
     * 状态代码。
     */
    private final Integer code;

    /**
     * 状态描述。
     */
    private final String desc;

    /**
     * 构造函数，用于创建枚举值。
     *
     * @param code 状态代码
     * @param desc 状态描述
     */
    YesOrNoEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * 获取状态代码。
     *
     * @return 状态代码
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 获取状态描述。
     *
     * @return 状态描述
     */
    public String getDesc() {
        return desc;
    }
}