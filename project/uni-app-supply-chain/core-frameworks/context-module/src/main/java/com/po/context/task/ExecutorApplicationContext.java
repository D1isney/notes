package com.po.context.task;


import com.po.context.task.event.ExecutorEvent;
import com.po.context.task.message.TaskMessageProcessor;

import java.util.List;

/**
 * 用于后台线程执行
 */
public interface ExecutorApplicationContext<T> {

    void startContext();

    boolean commit(TaskMessageProcessor<T> processor);

    boolean commit(List<TaskMessageProcessor<T>> processor);

    void closeContext();

    void fire(ExecutorEvent<T> event);

}
