package com.po.communication.tcp.listener;

import cn.hutool.core.collection.CollUtil;
import com.po.context.communication.IConnector;

import java.util.ArrayList;
import java.util.List;

public class DefaultServerListener<T> implements ServerListener<T> {

    private final List<ServerListener<T>> listeners = new ArrayList<>();

    public DefaultServerListener() {}

    public DefaultServerListener(List<ServerListener<T>> listeners) {
        if(!CollUtil.isEmpty(listeners)) this.listeners.addAll(listeners);
    }


    @Override
    public void onConnect(IConnector<T> iConnector) {
        for (ServerListener<T> listener : listeners) {
            listener.onConnect(iConnector);
        }
    }

    @Override
    public void connectSuccess(IConnector<T> iConnector) {
        for (ServerListener<T> listener : listeners) {
            listener.connectSuccess(iConnector);
        }
    }

    @Override
    public void onReceive(T t, IConnector<T> iConnector) {
        for (ServerListener<T> listener : listeners) {
            listener.onReceive(t, iConnector);
        }
    }

    @Override
    public void onFail(IConnector<T> iConnector, Throwable throwable) {
        for (ServerListener<T> listener : listeners) {
            listener.onFail(iConnector, throwable);
        }
    }

    @Override
    public void onConnectClose(IConnector<T> iConnector) {
        for (ServerListener<T> listener : listeners) {
            listener.onConnectClose(iConnector);
        }
    }

    public void add(ServerListener<T> robotListener){
        listeners.add(robotListener);
    }
    public void remove(ServerListener<T> robotListener){
        listeners.remove(robotListener);
    }
    public void clear(){
        listeners.clear();
    }

}
