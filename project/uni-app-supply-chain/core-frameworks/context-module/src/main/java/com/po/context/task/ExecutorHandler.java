package com.po.context.task;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.po.context.common.enums.exec.TaskMessageState;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.DateConstant;
import com.po.context.task.message.TaskMessageProcessor;
import com.po.context.thread.IdentityContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.util.Objects;

public abstract class ExecutorHandler<T> implements Runnable {

    private final Logger log = LoggerFactory.getLogger(getClass());

    private final TaskMessageProcessor<T> messageProcessor;
    private final TaskProcessorCompleteCallBack<T> taskProcessorCompleteCallBack;

    public ExecutorHandler(TaskMessageProcessor<T> messageProcessor, TaskProcessorCompleteCallBack<T> taskProcessorCompleteCallBack) {
        this.messageProcessor = messageProcessor;
        this.taskProcessorCompleteCallBack = taskProcessorCompleteCallBack;
    }

    @Override
    public void run() {
        execute(messageProcessor, taskProcessorCompleteCallBack);
    }

    protected void execute(TaskMessageProcessor<T> messageProcessor, TaskProcessorCompleteCallBack<T> taskProcessorCompleteCallBack){
        long startTime = System.currentTimeMillis();
        executeBeforeBuildContext(messageProcessor);
        TaskProcessor<T> p = messageProcessor.taskProcessor();
        T task = messageProcessor.message().task();
        long useTime = -1;
        TaskMessageState state = TaskMessageState.SUCCESS;
        try {
            log.info("【算法开始】=======" + businessThreadName() + "==============算法开始执行,时间:" + DateUtil.format(DateUtil.date(), DateConstant.DATE_TIME_PATTERN));
            p.process(task);
            useTime = System.currentTimeMillis() - startTime;
            messageProcessor.message().completeTime(DateUtil.date());
        } catch (Throwable e) {
            state = TaskMessageState.FAIL;
            Serializable messageId = businessThreadName();
            log.error("任务({})运行失败。", messageId, e);
            messageProcessor.message().setMsg(messageId + "任务运行失败:求解失败!");
            p.exception(task);
            if(e instanceof RRException){
                messageProcessor.message().setMsg(messageId + "运行失败，原因:" + e.getMessage());
            }
        }finally {
            p.complete(task);
            if(useTime > 0){
                log.info(String.format("【算法结束】========" + businessThreadName() + "================算法结束执行:%fs,"+ DateUtil.format(DateUtil.date(), DateConstant.DATE_TIME_PATTERN),useTime / 1000f));
            }
            if(Objects.nonNull(taskProcessorCompleteCallBack)) taskProcessorCompleteCallBack.callback(messageProcessor,state);
//            executeAfterBuildContext(messageProcessor);
        }
    }

    protected void executeBeforeBuildContext(TaskMessageProcessor<T> messageProcessor){
        IdentityContext.set(messageProcessor.message().commitUser());
    }

    protected void executeAfterBuildContext(TaskMessageProcessor<T> messageProcessor){
        IdentityContext.remove();
    }

    public String businessThreadName() {
        AssertUtil.isTrue(StrUtil.isEmpty(businessName()) || businessName().isBlank(),"业务名称不能为空!");
        StringBuilder stringBuilder = new StringBuilder(businessName()).append(CharacterConstants.AT);
        AssertUtil.isNull(taskId(),"任务唯一标识符不能为空!");
        stringBuilder.append(taskId());
        if(taskCode() != null) stringBuilder.append(CharacterConstants.COLON).append(taskId());
        if(!StrUtil.isEmpty(taskName())) stringBuilder.append(CharacterConstants.COLON).append(taskName());
        return stringBuilder.toString();
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize();
        IdentityContext.remove();
    }

    protected abstract String businessName();

    protected abstract String taskName();

    protected abstract String taskCode();

    protected abstract Serializable taskId();

    public TaskMessageProcessor<T> getMessageProcessor() {
        return messageProcessor;
    }

    public TaskProcessorCompleteCallBack<T> getTaskProcessorCompleteCallBack() {
        return taskProcessorCompleteCallBack;
    }
}
