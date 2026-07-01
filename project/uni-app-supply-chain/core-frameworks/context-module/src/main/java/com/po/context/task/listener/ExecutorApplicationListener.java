package com.po.context.task.listener;

import com.po.context.task.event.ExecutorEvent;

public interface ExecutorApplicationListener<T> {


    void onApplicationEvent(ExecutorEvent<T> event);

    void onApplicationStart(ExecutorEvent<T> event);

    void onApplicationStop(ExecutorEvent<T> event);

    void onInQueue(ExecutorEvent<T> event);

    void onStart(ExecutorEvent<T> event);

    void onComplete(ExecutorEvent<T> event);

    void onFail(ExecutorEvent<T> event);


}
