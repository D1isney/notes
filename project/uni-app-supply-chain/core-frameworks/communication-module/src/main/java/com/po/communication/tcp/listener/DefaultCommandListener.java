package com.po.communication.tcp.listener;

import com.po.context.common.utils.AssertUtil;
import com.po.context.communication.IConnector;
import com.po.context.communication.convert.CommandConvert;
import com.po.context.communication.processor.Command;
import com.po.context.communication.processor.CommandProcessor;

import java.util.ArrayList;
import java.util.List;

public class DefaultCommandListener<R,T> implements ServerListener<T>{


    private final List<CommandProcessor<R,T>> processors = new ArrayList<>();
    private final CommandConvert<R,T> convert;

    public DefaultCommandListener(List<CommandProcessor<R,T>> processors, CommandConvert<R,T> convert) {
        AssertUtil.isNotEmpty(processors, "processors must not be null or empty!");
        this.processors.addAll(processors);
        this.convert = convert;
    }



    @Override
    public void onConnect(IConnector<T> iConnector) {

    }

    @Override
    public void connectSuccess(IConnector<T> iConnector) {

    }

    @Override
    public void onReceive(T msg, IConnector<T> iConnector) {
        try {
            startProcess();
            Command<R> command = convert.deserialize(msg);
            processors.stream().filter(p->p.supports(command)).forEach(p-> {
                try {
                    p.process(command,iConnector);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }catch (Exception e) {
            e.printStackTrace();
        }finally {
            completeProcess();
        }
    }

    @Override
    public void onFail(IConnector<T> iConnector, Throwable throwable) {

    }

    @Override
    public void onConnectClose(IConnector<T> iConnector) {

    }

    public void startProcess(){}

    public void completeProcess(){}

}
