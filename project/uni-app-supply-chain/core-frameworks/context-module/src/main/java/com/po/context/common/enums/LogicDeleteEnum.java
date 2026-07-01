package com.po.context.common.enums;


/**
 * 逻辑删除枚举，用于表示数据是否被逻辑删除。
 * <p>
 * 逻辑删除是一种常见的数据管理方式，用于标记数据是否被“删除”，而实际上并不从数据库中删除数据。
 * 这种方式可以保留数据的历史记录，同时避免数据表中出现大量的删除记录。
 * </p>
 * <p>
 * 该枚举定义了两种状态：未删除（NOT_DELETE）和已删除（IS_DELETE）。
 * 每种状态都有一个对应的代码和描述。
 * </p>
 *
 * @see LogicDeleteEnum#NOT_DELETE
 * @see LogicDeleteEnum#IS_DELETE
 */
public enum LogicDeleteEnum {

    /**
     * 未删除状态。
     * <p>
     * 代码为0，表示数据未被逻辑删除。
     * </p>
     */
    NOT_DELETE(0, "未删除"),

    /**
     * 已删除状态。
     * <p>
     * 代码为1，表示数据已被逻辑删除。
     * </p>
     */
    IS_DELETE(1, "已删除");

    /**
     * 状态代码。
     */
    private final Integer code;

    /**
     * 状态描述。
     */
    private final String desc;

    /**
     * 构造函数，用于创建逻辑删除枚举值。
     *
     * @param code 状态代码
     * @param desc 状态描述
     */
    LogicDeleteEnum(Integer code, String desc) {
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