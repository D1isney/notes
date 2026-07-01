package com.po.communication.tcp.server;

import com.po.communication.tcp.listener.ListenerProcessor;
import com.po.communication.tcp.listener.ServerListener;
import com.po.context.constant.communication.TcpConnectorState;

import java.util.List;

import static com.po.context.constant.communication.TcpConnectorState.CONNECTED;
import static com.po.context.constant.communication.TcpConnectorState.UN_CONNECTED;

public abstract class IConnectStateManager<T> extends IConnectProcessorManager<T> {

    private TcpConnectorState state = UN_CONNECTED;

    @Override
    public void changeConnectStatus(TcpConnectorState state) {
        this.state = state;
        try {
            List<ServerListener<T>> serverListeners = getServerListeners();
            if(CONNECTED.equals(state)) {
                ListenerProcessor.processOnConnectSuccess(serverListeners,this);
            }else if(TcpConnectorState.FAIL.equals(state)) {
                ListenerProcessor.processOnFailure(serverListeners,this);
            }else if(TcpConnectorState.UN_CONNECTED.equals(state)) {
                ListenerProcessor.processOnClose(serverListeners,this);
            }else if(TcpConnectorState.CONNECTING.equals(state)) {
                ListenerProcessor.processOnConnect(serverListeners,this);
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    abstract protected void startComplete();

    abstract protected void ready();

    abstract protected void close();


    @Override
    public TcpConnectorState connectStatus() {
        return state;
    }

    @Override
    public boolean isConnected() {
        return CONNECTED.equals(state);
    }
}
