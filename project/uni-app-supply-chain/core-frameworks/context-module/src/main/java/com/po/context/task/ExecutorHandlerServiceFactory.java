package com.po.context.task;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

public interface ExecutorHandlerServiceFactory {

    ExecutorService getExecutorService(ThreadFactory threadFactory);

}
