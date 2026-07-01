package com.po.context.task;

import com.po.context.common.enums.exec.TaskMessageState;
import com.po.context.task.message.TaskMessageProcessor;

public interface TaskProcessorCompleteCallBack<T> {

    void callback(TaskMessageProcessor<T> processor, TaskMessageState state);

}
