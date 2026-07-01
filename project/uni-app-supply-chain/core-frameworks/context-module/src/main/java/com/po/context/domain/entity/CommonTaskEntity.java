package com.po.context.domain.entity;

/**
 * 用于线程池任务继承
 */

public abstract class CommonTaskEntity extends BaseEntity{

    private String name;

    private String code;


    public CommonTaskEntity() {
    }

    public CommonTaskEntity(Long taskId, String name, String code) {
        this.name = name;
        this.code = code;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
