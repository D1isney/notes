package com.po.context.communication.processor;

import com.po.context.communication.IConnector;

public interface CommandProcessor<R,T> {

    boolean supports(Command<R> command);

    void process(Command<R> command, IConnector<T> connector) throws Exception;

}
