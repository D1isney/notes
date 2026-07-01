package com.po.context.domain.vo;

import com.po.context.domain.entity.BaseEntity;

import java.io.Serial;
import java.io.Serializable;


public class BaseVO extends BaseEntity implements Serializable {

    /**
     * 序列化版本号。
     * <p>
     * 用于确保反序列化时的兼容性。
     * </p>
     */
    @Serial
    private static final long serialVersionUID = 1L;

    private String createName;

    private String updateName;

    public String getCreateName() {
        return createName;
    }

    public void setCreateName(String createName) {
        this.createName = createName;
    }

    public String getUpdateName() {
        return updateName;
    }

    public void setUpdateName(String updateName) {
        this.updateName = updateName;
    }
}