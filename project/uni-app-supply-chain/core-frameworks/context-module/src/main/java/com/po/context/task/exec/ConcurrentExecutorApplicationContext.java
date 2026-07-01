package com.po.context.task.exec;

import com.po.context.task.ExecutorHandler;
import com.po.context.task.ExecutorHandlerFactory;
import com.po.context.task.message.TaskMessageProcessor;

import java.util.concurrent.ExecutorService;

public class ConcurrentExecutorApplicationContext<T> extends AbstractAlgorithmExecutorApplicationContext<T> {


    private final ExecutorService executorService;

    public ConcurrentExecutorApplicationContext(ExecutorHandlerFactory<T> executorHandlerFactory, ExecutorService executorService) {
        super(executorHandlerFactory);
        this.executorService = executorService;
    }




    @Override
    protected boolean taskInQueueShouldBeAdd(TaskMessageProcessor<T> processor) {
        return false;
    }


    @Override
    protected void exec(ExecutorHandler<T> handler) {
        executorService.execute(handler);
    }

    @Override
    protected boolean busy() {
        return false;
    }

}
