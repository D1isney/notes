package com.po.context.task.event;


import com.po.context.common.enums.exec.event.ExecutorEventTypeEnum;
import com.po.context.task.ExecutorApplicationContext;
import com.po.context.task.listener.ExecutorApplicationListener;
import com.po.context.task.message.TaskMessageProcessor;
import com.po.context.task.message.TaskMessageProcessorAdaptor;

import java.util.List;

public class CommonExecutorEvent<T> implements ExecutorEvent<T> {


    private final TaskMessageProcessor<T> taskMessageProcessorAdaptor;

    private final List<ExecutorApplicationListener<T>> listeners;

    private final ExecutorEventTypeEnum eventType;

    private final ExecutorApplicationContext<T> applicationContext;

    public CommonExecutorEvent(CommonExecutorEventBuild<T> executorEventBuild){
        this.taskMessageProcessorAdaptor = executorEventBuild.getTaskMessageAdaptor();
        this.listeners = executorEventBuild.getListeners();
        this.eventType = executorEventBuild.getEventType();
        this.applicationContext = executorEventBuild.getApplicationContext();
    }

    public CommonExecutorEvent(TaskMessageProcessorAdaptor<T> taskMessageProcessorAdaptor, List<ExecutorApplicationListener<T>> listeners, ExecutorEventTypeEnum eventType, ExecutorApplicationContext<T> applicationContext) {
        this.taskMessageProcessorAdaptor = taskMessageProcessorAdaptor;
        this.listeners = listeners;
        this.eventType = eventType;
        this.applicationContext = applicationContext;
    }



    @Override
    public TaskMessageProcessor<T> source() {
        return taskMessageProcessorAdaptor;
    }

    @Override
    public ExecutorEventTypeEnum type() {
        return eventType;
    }

    @Override
    public ExecutorApplicationContext<T> applicationContext() {
        return applicationContext;
    }

    @Override
    public List<ExecutorApplicationListener<T>> listeners() {
        return listeners;
    }

    public static class CommonExecutorEventBuild<T>{

        private TaskMessageProcessor<T> taskMessageAdaptor;

        private List<ExecutorApplicationListener<T>> listeners;

        private ExecutorEventTypeEnum eventType;

        private ExecutorApplicationContext<T> applicationContext;

        @SuppressWarnings({"rawtypes","path"})
        public static <T> CommonExecutorEventBuild<T> create() {
            return new CommonExecutorEventBuild<>();
        }

        public CommonExecutorEvent<T> build(){
            return new CommonExecutorEvent<>(this);
        }


        public CommonExecutorEventBuild<T> taskMessage(TaskMessageProcessor<T> taskMessageAdaptor) {
            this.taskMessageAdaptor = taskMessageAdaptor;
            return this;
        }
        public CommonExecutorEventBuild<T> listeners(List<ExecutorApplicationListener<T>> listeners) {
            this.listeners = listeners;
            return this;
        }
        public CommonExecutorEventBuild<T> eventType(ExecutorEventTypeEnum eventType) {
            this.eventType = eventType;
            return this;
        }
        public CommonExecutorEventBuild<T> applicationContext(ExecutorApplicationContext<T> applicationContext) {
            this.applicationContext = applicationContext;
            return this;
        }



        public TaskMessageProcessor<T> getTaskMessageAdaptor() {
            return taskMessageAdaptor;
        }

        public List<ExecutorApplicationListener<T>> getListeners() {
            return listeners;
        }

        public ExecutorEventTypeEnum getEventType() {
            return eventType;
        }

        public ExecutorApplicationContext<T> getApplicationContext() {
            return applicationContext;
        }

    }

}
