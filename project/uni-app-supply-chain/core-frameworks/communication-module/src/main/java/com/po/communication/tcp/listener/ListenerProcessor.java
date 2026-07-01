package com.po.communication.tcp.listener;

import com.po.context.communication.IConnector;

import java.util.List;

public class ListenerProcessor {


    public static <T> void processOnConnectSuccess(List<ServerListener<T>> listeners, IConnector<T> iConnector){
        for (ServerListener<T> listener : listeners) {
            listener.connectSuccess(iConnector);
        }
    }

    public static <T> void processOnFailure(List<ServerListener<T>> listeners, IConnector<T> iConnector){
        for (ServerListener<T> listener : listeners) {
            listener.onConnectClose(iConnector);
        }
    }

    public static <T> void processOnClose(List<ServerListener<T>> listeners, IConnector<T> iConnector){
        for (ServerListener<T> listener : listeners) {
            listener.onConnectClose(iConnector);
        }
    }

    public static <T> void processOnConnect(List<ServerListener<T>> listeners, IConnector<T> iConnector){
        for (ServerListener<T> listener : listeners) {
            listener.onConnect(iConnector);
        }
    }

    public static <T> void processOnReceive(List<ServerListener<T>> listeners, T t,IConnector<T> iConnector){
        for (ServerListener<T> listener : listeners) {
            listener.onReceive(t, iConnector);
        }
    }


}
