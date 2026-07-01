package com.po.context.task.exec;

import com.po.context.task.AbstractExecutorApplicationContext;
import com.po.context.task.ExecutorHandlerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 提供一个执行算法的执行模块
 * @param <T>
 */
public abstract class AbstractAlgorithmExecutorApplicationContext<T> extends AbstractExecutorApplicationContext<T> {


    private final Logger log = LoggerFactory.getLogger(getClass());

    public AbstractAlgorithmExecutorApplicationContext(ExecutorHandlerFactory<T> executorHandlerFactory) {
        super(executorHandlerFactory);
    }


}
