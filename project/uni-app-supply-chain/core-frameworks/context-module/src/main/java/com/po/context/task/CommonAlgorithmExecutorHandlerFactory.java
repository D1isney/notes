package com.po.context.task;

import com.po.context.domain.entity.CommonTaskEntity;
import com.po.context.task.message.TaskMessageProcessor;

public class CommonAlgorithmExecutorHandlerFactory implements ExecutorHandlerFactory<CommonTaskEntity> {

    private final String businessName;

    public CommonAlgorithmExecutorHandlerFactory(String businessName){
        this.businessName = businessName;
    }

    public ExecutorHandler<CommonTaskEntity> create(String businessName,TaskMessageProcessor<CommonTaskEntity> messageProcessor, TaskProcessorCompleteCallBack<CommonTaskEntity> taskProcessorCompleteCallBack){
        return new CommonAlgorithmTaskExecutorHandler(businessName,messageProcessor,taskProcessorCompleteCallBack);
    }


    @Override
    public ExecutorHandler<CommonTaskEntity> create(TaskMessageProcessor<CommonTaskEntity> messageProcessor, TaskProcessorCompleteCallBack<CommonTaskEntity> taskProcessorCompleteCallBack) {
        return create(businessName,messageProcessor,taskProcessorCompleteCallBack);
    }



}
