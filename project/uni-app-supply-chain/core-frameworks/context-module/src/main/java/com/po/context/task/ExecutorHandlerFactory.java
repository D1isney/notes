package com.po.context.task;

import com.po.context.task.message.TaskMessageProcessor;

public interface ExecutorHandlerFactory<T> {

    ExecutorHandler<T> create(TaskMessageProcessor<T> messageProcessor, TaskProcessorCompleteCallBack<T> taskProcessorCompleteCallBack);

}
