package com.po.context.task;

public interface TaskProcessor<T> {

    void process(T task);

    void complete(T task);

    void exception(T task);

}
