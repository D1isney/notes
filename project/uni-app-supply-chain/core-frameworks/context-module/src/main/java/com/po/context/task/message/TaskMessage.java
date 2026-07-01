package com.po.context.task.message;

import com.po.context.auth.IdentifyMember;
import com.po.context.common.enums.exec.TaskMessageState;

import java.io.Serializable;
import java.util.Date;

public interface TaskMessage<T>{

    Serializable id();//任务id

    //任务源数据
    T task(); //任务

    /**
     * 提交用户
     * @return
     */
    IdentifyMember commitUser();//提交的用户

    /**
     * 任务状态
     * @return
     */
    TaskMessageState state();

    /**
     * 提交时间
     * @return
     */
    Date commitTime();

    /**
     * 开始时间
     * @return
     */
    Date startTime();

    /**
     * 结束时间
     * @return
     */
    Date completeTime();

    String msg();

    void setMsg(String message);

    TaskMessage<T> state(TaskMessageState state);

    TaskMessage<T> startTime(Date time);

    TaskMessage<T> completeTime(Date time);

}
