package com.po.context.task.exec;

import com.po.context.task.ExecutorHandler;
import com.po.context.task.ExecutorHandlerFactory;
import com.po.context.task.message.TaskMessageProcessor;
import org.apache.tomcat.util.threads.VirtualThreadExecutor;
import org.springframework.core.task.VirtualThreadTaskExecutor;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class SingleExecutorApplicationContext<T> extends AbstractAlgorithmExecutorApplicationContext<T> {

    public static final int DEFAULT_QUEUE_LIMIT = 20;

    public static final int DEFAULT_KEEP_ALIVE = 120;

    private final int queueLimit;

    private final BlockingQueue<ExecutorHandler<T>> queue;

    private final AtomicBoolean started = new AtomicBoolean(false);

    private final int keepAlive;

    private final TimeUnit timeUnit;

    public SingleExecutorApplicationContext(ExecutorHandlerFactory<T> executorHandlerFactory) {
        this(DEFAULT_QUEUE_LIMIT,DEFAULT_KEEP_ALIVE,TimeUnit.SECONDS,executorHandlerFactory,new LinkedBlockingQueue<>());
    }

    public SingleExecutorApplicationContext(int queueLimit,int keepAlive,TimeUnit timeUnit,ExecutorHandlerFactory<T> executorHandlerFactory, BlockingQueue<ExecutorHandler<T>> queue) {
        super(executorHandlerFactory);
        this.queueLimit = queueLimit;
        this.queue = queue;
        this.keepAlive = keepAlive;
        this.timeUnit = timeUnit;
    }

    @Override
    protected boolean taskInQueueShouldBeAdd(TaskMessageProcessor<T> processor) {
        return true;
    }


    @Override
    protected void exec(ExecutorHandler<T> handler) {
        queue.add(handler);
        if(started.get()) return;
        if(started.compareAndSet(false, true))   new Thread(this::doExec).start();

    }

    @Override
    protected boolean busy() {
        return queueLimit != -1 && queue.size() < queueLimit;
    }

    private void doExec(){
        try {
            ExecutorHandler<T> handler = null;
            while ((handler = queue.poll(keepAlive,timeUnit)) != null) {
                Thread.currentThread().setName(handler.businessThreadName());
                handler.run();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            started.set(false);
        }
    }



}
