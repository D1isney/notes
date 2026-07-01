package com.po.context.task;

import cn.hutool.core.collection.CollUtil;
import com.po.context.common.enums.exec.TaskMessageState;
import com.po.context.common.enums.exec.event.ExecutorEventTypeEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.task.event.CommonExecutorEvent;
import com.po.context.task.event.ExecutorEvent;
import com.po.context.task.listener.ExecutorApplicationListener;
import com.po.context.task.message.TaskMessageProcessor;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

public abstract class AbstractExecutorApplicationContext<T> implements ExecutorApplicationContext<T> {

    private final List<ExecutorApplicationListener<T>> listener;

    private final Queue<TaskMessageProcessor<T>> taskMessageList; //初始化的队列
    //正在执行的队列
    private final Queue<TaskMessageProcessor<T>> executingTaskMessageList = new ConcurrentLinkedDeque<>();//正在执行中的队列
    //已经完成任务的队列
    private final Queue<TaskMessageProcessor<T>> completedTaskMessageList = new ConcurrentLinkedQueue<>();

    private final Object LISTENER_LOCK = new Object();

    private final Object QUEUE_LOCK = new Object();

    private TaskMessageProcessor<T> cur;

    private final ExecutorHandlerFactory<T> executorHandlerFactory;

    public AbstractExecutorApplicationContext(ExecutorHandlerFactory<T> executorHandlerFactory) {
        this(new ArrayList<>(), new ConcurrentLinkedDeque<>(),executorHandlerFactory);
    }

    public AbstractExecutorApplicationContext(List<ExecutorApplicationListener<T>> listener,Queue<TaskMessageProcessor<T>> taskMessageList,ExecutorHandlerFactory<T> executorHandlerFactory) {
        this.listener = listener;
        this.taskMessageList = taskMessageList;
        this.executorHandlerFactory = executorHandlerFactory;
    }

    /**
     * 任务提交
     * @param processor
     */
    @Override
    public boolean commit(TaskMessageProcessor<T> processor) {
        return commit(Collections.singletonList(processor));
    }


    private boolean checkTaskInQueue(TaskMessageProcessor<T> processor,TaskMessageProcessor<T> cur) {
        if(taskMessageList.stream().map(TaskMessageProcessor::message).anyMatch(id -> id.equals(processor.message().id())) || (cur != null && cur.message().id().equals(processor.message().id()))) {
            //当任务在队列中
            return taskInQueueShouldBeAdd(processor);
        }
        return true;
    }

    private boolean checkTaskInQueue(List<TaskMessageProcessor<T>> processor,TaskMessageProcessor<T> cur) {
        for (TaskMessageProcessor<T> p : processor) {
            boolean b = checkTaskInQueue(p, cur);
            if(!b) return false;
        }
        return true;
    }

    protected abstract boolean taskInQueueShouldBeAdd(TaskMessageProcessor<T> processor);

    @Override
    public boolean commit(List<TaskMessageProcessor<T>> processor) {
        if(CollUtil.isEmpty(processor) || processor.stream().anyMatch(Objects::isNull)) return false;
        //1、快速检查任务是否在队列中
        TaskMessageProcessor<T> cur = this.cur;
        boolean r = checkTaskInQueue(processor, cur);
        if(!r) return false;
        synchronized (QUEUE_LOCK) {
            r = checkTaskInQueue(processor, cur);
            if(!r) return false;
            add2Queue(processor); //添加到队列中
            dispatch();
            return true;
        }
    }

    protected void dispatch() {
        boolean busy = busy();//当前是否繁忙
        if(busy || getTaskMessageList().isEmpty()) return;
        synchronized (QUEUE_LOCK) {
           busy = busy();
            while (!busy && !getTaskMessageList().isEmpty()){ //如果不繁忙,那么直接执行任务
                TaskMessageProcessor<T> poll = getTaskMessageList().poll();
                if(Objects.nonNull(poll)){
                    poll.message().state(TaskMessageState.EXECUTING);
                    getExecutingTaskMessageList().offer(poll);
                    fire(poll.message().state(),ExecutorEventTypeEnum.ON_START,poll);
                    exec(poll,getTaskProcessorCompleteCallBack());
                }
                busy = busy();
            }
        }
    }

    protected void add2Queue(List<TaskMessageProcessor<T>> processor){
        for (TaskMessageProcessor<T> p : processor) {
            getTaskMessageList().add(p);
            fire(TaskMessageState.IN_QUEUE,ExecutorEventTypeEnum.ON_IN_QUEUE,p);
        }
    }

    /**
     * 该函数实现应该是一个异步执行的实现
     * @param processorList
     * @param callBack
     */
    protected void exec(TaskMessageProcessor<T> processorList,TaskProcessorCompleteCallBack<T> callBack){
        ExecutorHandler<T> handler = executorHandlerFactory.create(processorList, callBack);
        exec(handler);
    }

    protected abstract void exec(ExecutorHandler<T> handler);

    @Override
    public void fire(ExecutorEvent<T> event){
        AssertUtil.isEmpty(event,"事件不能为空!");
        AssertUtil.isNull(event.type(),"事件的类型不能为空!");
        AssertUtil.checkLessThan(event.type().getCode(),ExecutorEventTypeEnum.ON_EVENT.getCode(),"事件类型错误!");
        AssertUtil.checkGreaterThan(event.type().getCode(),ExecutorEventTypeEnum.ON_FAIL.getCode(),"事件类型错误!");
        synchronized (LISTENER_LOCK) {
            try {
                switch (event.type()){ //执行事件
                    case ON_EVENT: //有事件发生
                        onApplicationEvent(event);
                    case ON_APPLICATION_START: //上下文启动
                        onApplicationStart(event);
                    case ON_APPLICATION_STOP: //上下文结束
                        onApplicationStop(event);
                    case ON_IN_QUEUE: //任务入队
                        onInQueue(event);
                    case ON_START: //任务开始
                        onStart(event);
                    case ON_COMPLETE: //任务执行完成 -- 成功
                        onComplete(event);
                    case ON_FAIL: //任务执行-- 失败
                        onFail(event);
                    default: break;
                }
            }catch (Throwable t){
                t.printStackTrace();
            }
        }
    }


    protected TaskProcessorCompleteCallBack<T> getTaskProcessorCompleteCallBack() {
        return (messageProcessor, taskMessageState) -> {
            if(messageProcessor != null && TaskMessageState.EXECUTING.equals(messageProcessor.message().state())){
                removeFromExecutingQueue(messageProcessor);//执行完成,将任务从执行队列中移除,并且将其放到完成队列中
                messageProcessor.message().state(taskMessageState);
                //修改状态,并将其丢到任务完成队列中
                add2CompleteQueue(messageProcessor);
                fire(taskMessageState,TaskMessageState.SUCCESS.equals(taskMessageState) ? ExecutorEventTypeEnum.ON_COMPLETE : ExecutorEventTypeEnum.ON_FAIL,messageProcessor);
            }
            dispatch();
        };
    }

    public Queue<TaskMessageProcessor<T>> getCompletedTaskMessageList() {
        return completedTaskMessageList;
    }

    public Queue<TaskMessageProcessor<T>> getExecutingTaskMessageList() {
        return executingTaskMessageList;
    }

    public Queue<TaskMessageProcessor<T>> getTaskMessageList() {
        return taskMessageList;
    }

    public TaskMessageProcessor<T> getCur() {
        return cur;
    }

    public void setCur(TaskMessageProcessor<T> cur) {
        this.cur = cur;
    }

    protected abstract boolean busy();

    protected void removeFromExecutingQueue(TaskMessageProcessor<T> taskMessage) {
        synchronized (QUEUE_LOCK) {
            getExecutingTaskMessageList().remove(taskMessage);
        }
    }

    protected void add2CompleteQueue(TaskMessageProcessor<T> taskMessage) {
        synchronized (QUEUE_LOCK) {
            getCompletedTaskMessageList().add(taskMessage);
        }
    }



    protected void fire(TaskMessageState taskMessageState, ExecutorEventTypeEnum eventType, TaskMessageProcessor<T> processor){
        processor.message().state(taskMessageState);
        fire(buildEvent().applicationContext(this).listeners(listener).eventType(eventType).taskMessage(processor).build());
    }



    @Override
    public void startContext() {
        fire(buildEvent().eventType(ExecutorEventTypeEnum.ON_APPLICATION_START).listeners(listener).applicationContext(this).build());
    }

    @Override
    public void closeContext() {
        fire(buildEvent().eventType(ExecutorEventTypeEnum.ON_APPLICATION_STOP).listeners(listener).applicationContext(this).build());
    }

    public CommonExecutorEvent.CommonExecutorEventBuild<T> buildEvent(){
        return CommonExecutorEvent.CommonExecutorEventBuild.create();
    }


    public void onInQueue(ExecutorEvent<T> event){
        if(CollUtil.isNotEmpty(listener)){
            for (ExecutorApplicationListener<T> executorApplicationListener : listener) {
                executorApplicationListener.onInQueue(event);
            }
        }
    }


    public void onApplicationStart(ExecutorEvent<T> event){
        if(CollUtil.isNotEmpty(listener)){
            for (ExecutorApplicationListener<T> executorApplicationListener : listener) {
                executorApplicationListener.onApplicationStart(event);
            }
        }
    }

    public void onApplicationStop(ExecutorEvent<T> event){
        if(CollUtil.isNotEmpty(listener)){
            for (ExecutorApplicationListener<T> executorApplicationListener : listener) {
                executorApplicationListener.onApplicationStop(event);
            }
        }
    }

    public void onApplicationEvent(ExecutorEvent<T> event){
        if(CollUtil.isNotEmpty(listener)){
            for (ExecutorApplicationListener<T> executorApplicationListener : listener) {
                executorApplicationListener.onApplicationEvent(event);
            }
        }
    }

    public void onStart(ExecutorEvent<T> event){
        if(CollUtil.isNotEmpty(listener)){
            for (ExecutorApplicationListener<T> executorApplicationListener : listener) {
                executorApplicationListener.onStart(event);
            }
        }
    }
    public void onComplete(ExecutorEvent<T> event){
        if(CollUtil.isNotEmpty(listener)){
            for (ExecutorApplicationListener<T> executorApplicationListener : listener) {
                executorApplicationListener.onComplete(event);
            }
        }
    }

    public void onFail(ExecutorEvent<T> event){
        if(CollUtil.isNotEmpty(listener)){
            for (ExecutorApplicationListener<T> executorApplicationListener : listener) {
                executorApplicationListener.onFail(event);
            }
        }
    }
}
