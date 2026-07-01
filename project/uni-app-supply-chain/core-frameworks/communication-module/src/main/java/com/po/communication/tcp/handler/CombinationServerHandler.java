package com.po.communication.tcp.handler;

import com.po.context.communication.IConnector;
import io.netty.channel.SimpleChannelInboundHandler;

public abstract class CombinationServerHandler<T> extends SimpleChannelInboundHandler<T> {


    private IConnector<T> connector;

    public CombinationServerHandler() {
    }

    public CombinationServerHandler(IConnector<T> connector) {
        this.connector = connector;
    }


    public IConnector<T> getConnector() {
        return connector;
    }

    public void setConnector(IConnector<T> connector) {
        this.connector = connector;
    }




}
