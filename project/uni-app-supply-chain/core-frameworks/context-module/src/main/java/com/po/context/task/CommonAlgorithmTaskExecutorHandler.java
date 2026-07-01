package com.po.context.task;

import com.po.context.common.utils.AssertUtil;
import com.po.context.domain.entity.CommonTaskEntity;
import com.po.context.task.message.TaskMessageProcessor;

import java.io.Serializable;

public class CommonAlgorithmTaskExecutorHandler extends ExecutorHandler<CommonTaskEntity>{

    private final String businessName;

    public CommonAlgorithmTaskExecutorHandler(String businessName,TaskMessageProcessor<CommonTaskEntity> messageProcessor, TaskProcessorCompleteCallBack<CommonTaskEntity> taskProcessorCompleteCallBack) {
        super(messageProcessor, taskProcessorCompleteCallBack);
        AssertUtil.isEmpty(businessName, "businessName must not be null");
        this.businessName = businessName;
    }

    @Override
    protected String businessName() {
        return businessName;
    }


    @Override
    protected String taskName() {
        return getMessageProcessor().message().task().getName();
    }

    @Override
    protected String taskCode() {
        return getMessageProcessor().message().task().getCode();
    }

    @Override
    protected Serializable taskId() {
        return getMessageProcessor().message().task().getId();
    }


}
