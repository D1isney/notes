package com.po.context.task.message;

import cn.hutool.core.date.DateUtil;
import com.po.context.auth.IdentifyMember;
import com.po.context.common.enums.exec.TaskMessageState;

import java.io.Serializable;
import java.util.Date;

public class TaskMessageAdaptor<T> implements TaskMessage<T>{

    private final Serializable id;

    private final T task;

    private final IdentifyMember commitUser;

    private TaskMessageState state = TaskMessageState.INIT;

    private final Date commitTime = DateUtil.date();

    private Date startTime;

    private Date completeTime;

    private String msg;

    public TaskMessageAdaptor(Serializable id, T task, IdentifyMember commitUser) {
        this.id = id;
        this.task = task;
        this.commitUser = commitUser;
    }

    @Override
    public Serializable id() {
        return id;
    }

    @Override
    public T task() {
        return task;
    }

    @Override
    public IdentifyMember commitUser() {
        return commitUser;
    }

    @Override
    public TaskMessageState state() {
        return state;
    }

    @Override
    public Date commitTime() {
        return commitTime;
    }

    @Override
    public Date startTime() {
        return startTime;
    }

    @Override
    public Date completeTime() {
        return completeTime;
    }

    @Override
    public String msg() {
        return msg;
    }

    @Override
    public void setMsg(String message) {
        this.msg = message;
    }

    @Override
    public TaskMessage<T> state(TaskMessageState state) {
        this.state = state;
        return this;
    }

    @Override
    public TaskMessage<T> startTime(Date time) {
        this.startTime = time;
        return this;
    }

    @Override
    public TaskMessage<T> completeTime(Date time) {
        completeTime = time;
        return this;
    }
}
