package com.po.context.task.message;

import com.po.context.auth.IdentifyMember;
import com.po.context.task.TaskProcessor;

import java.io.Serializable;

public abstract class TaskMessageProcessorAdaptor<T> implements Serializable,TaskMessageProcessor<T> {


    private final TaskProcessor<T> processor;

    private final TaskMessageAdaptor<T> message;

    public TaskMessageProcessorAdaptor(Serializable id, T task, TaskProcessor<T> processor, IdentifyMember commitUser) {
        this.processor = processor;
        this.message = new TaskMessageAdaptor<>(id,task,commitUser);
    }

    @Override
    public TaskProcessor<T> taskProcessor() {
        return processor;
    }

    @Override
    public TaskMessage<T> message() {
        return message;
    }
}
