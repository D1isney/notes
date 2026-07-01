package com.po.context.task.event;

import com.po.context.common.enums.exec.event.ExecutorEventTypeEnum;
import com.po.context.task.ExecutorApplicationContext;
import com.po.context.task.listener.ExecutorApplicationListener;
import com.po.context.task.message.TaskMessageProcessor;

import java.util.List;

/**
 * 监听事件
 * @param <T>
 */
public interface ExecutorEvent<T> {

    TaskMessageProcessor<T> source();

    ExecutorEventTypeEnum type();

    ExecutorApplicationContext<T> applicationContext();

    List<ExecutorApplicationListener<T>> listeners();

}
