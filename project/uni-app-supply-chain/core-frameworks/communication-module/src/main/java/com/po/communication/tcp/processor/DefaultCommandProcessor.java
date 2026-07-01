package com.po.communication.tcp.processor;

import com.po.context.communication.IConnector;
import com.po.context.communication.processor.Command;
import com.po.context.communication.processor.CommandProcessor;

public class DefaultCommandProcessor<R,T> implements CommandProcessor<R,T> {



    @Override
    public boolean supports(Command<R> command) {
        return false;
    }

    @Override
    public void process(Command<R> command, IConnector<T> iConnector) throws Exception {

    }
}
