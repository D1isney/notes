package com.po.context.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.constant.DateConstant;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 基础实体类，提供通用的实体属性。
 * <p>
 * 该类包含了所有实体类共有的基础属性，如ID、创建人ID、更新人ID、创建时间、更新时间等。
 * 这些属性在大多数业务实体中都会被用到，因此被提取出来作为一个基础类。
 * </p>
 * <p>
 * 实体类的序列化版本号用于确保反序列化时的兼容性。
 * </p>
 *
 * @see Serializable
 * @see TableId
 * @see TableField
 */
public abstract class BaseEntity implements Serializable {
    /**
     * 序列化版本号。
     * <p>
     * 用于确保反序列化时的兼容性。
     * </p>
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 实体ID。
     * <p>
     * 使用@TableId注解标记为主键，自动增长类型。
     * </p>
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 创建人ID。
     * <p>
     * 使用@TableField注解标记为插入时填充。
     * </p>
     */
    @TableField(fill = FieldFill.INSERT)
    private Long createId;

    /**
     * 更新人ID。
     * <p>
     * 使用@TableField注解标记为插入和更新时填充。
     * </p>
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Long updateId;

    /**
     * 创建时间。
     * <p>
     * 使用@TableField注解标记为插入时填充。
     * </p>
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = DateConstant.DATE_TIME_PATTERN, timezone = "GMT+8")
    @DateTimeFormat(pattern = DateConstant.DATE_TIME_PATTERN,iso = DateTimeFormat.ISO.DATE_TIME)
    private Date createTime;

    /**
     * 更新时间。
     * <p>
     * 使用@TableField注解标记为插入和更新时填充。
     * </p>
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @JsonFormat(pattern = DateConstant.DATE_TIME_PATTERN, timezone = "GMT+8")
    @DateTimeFormat(pattern = DateConstant.DATE_TIME_PATTERN,iso = DateTimeFormat.ISO.DATE_TIME)
    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCreateId() {
        return createId;
    }

    public void setCreateId(Long createId) {
        this.createId = createId;
    }

    public Long getUpdateId() {
        return updateId;
    }

    public void setUpdateId(Long updateId) {
        this.updateId = updateId;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "BaseEntity{}";
    }
}