package com.po.context.task;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public class ExecuteHandlerThreadFactory implements ThreadFactory {

    @Override
    public Thread newThread(Runnable r) {
        if(r instanceof ExecutorHandler<?> handler) {
            Thread t = new Thread(r, handler.businessThreadName());
            if (t.isDaemon())
                t.setDaemon(false);
            if (t.getPriority() != Thread.NORM_PRIORITY)
                t.setPriority(Thread.NORM_PRIORITY);
            return t;
        }
        return Executors.defaultThreadFactory().newThread(r);
    }


}
