package com.po.context.task.message;

import com.po.context.auth.IdentifyMember;
import com.po.context.task.TaskProcessor;
import com.po.context.thread.IdentityContext;

import java.io.Serializable;

public class CommonTaskMessageProcessorAdaptor<T> extends TaskMessageProcessorAdaptor<T> {

    public CommonTaskMessageProcessorAdaptor(Serializable id, T task, TaskProcessor<T> processor, IdentifyMember commitUser) {
        super(id, task, processor, commitUser);
    }

    public CommonTaskMessageProcessorAdaptor(Serializable id, T task, TaskProcessor<T> processor) {
        this(id,task,processor,IdentityContext.get());
    }


}
