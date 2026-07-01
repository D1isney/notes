package com.po.context.task.build;

import com.po.context.auth.IdentifyMember;
import com.po.context.task.TaskProcessor;
import com.po.context.task.message.CommonTaskMessageProcessorAdaptor;
import com.po.context.task.message.TaskMessageProcessor;

import java.io.Serializable;

public class TaskMessageProcessorBuild<T> {

    private TaskProcessor<T> processor;

    private Serializable id;

    private T task;

    private IdentifyMember commitUser;


    public static <T> TaskMessageProcessorBuild<T> newBuild() {
        return new TaskMessageProcessorBuild<>();
    }

    public TaskMessageProcessorBuild<T> id(Serializable id) {
        this.id = id;
        return this;
    }

    public TaskMessageProcessorBuild<T> task(T task) {
        this.task = task;
        return this;
    }

    public TaskMessageProcessorBuild<T> commitUser(IdentifyMember commitUser) {
        this.commitUser = commitUser;
        return this;
    }

    public TaskMessageProcessorBuild<T> processor(TaskProcessor<T> processor) {
        this.processor = processor;
        return this;
    }

    public TaskMessageProcessor<T> build() {
        return new CommonTaskMessageProcessorAdaptor<>(id, task, processor, commitUser);
    }






}
