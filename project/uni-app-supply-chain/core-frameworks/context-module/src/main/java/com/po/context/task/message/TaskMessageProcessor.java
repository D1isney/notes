package com.po.context.task.message;

import com.po.context.task.TaskProcessor;

public interface TaskMessageProcessor<T> {


    //任务执行器
    TaskProcessor<T> taskProcessor();//任务执行器

    //任务消息
    TaskMessage<T> message();


}
