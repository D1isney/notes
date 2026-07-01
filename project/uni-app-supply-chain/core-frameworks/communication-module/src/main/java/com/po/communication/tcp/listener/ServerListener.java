package com.po.communication.tcp.listener;

import com.po.context.communication.IConnector;

public interface ServerListener<T> {

    void onConnect(IConnector<T> iConnector);

    /**
     * 连接成功的回调
     */
    void connectSuccess(IConnector<T> iConnector);


    /**
     * 核心的消息接收函数,
     * 服务端的所有消息都有这个函数处理
     * @param t
     */
    void onReceive(T t,IConnector<T> iConnector);


    /**
     * 连接客户端异常回调
     */
    void onFail(IConnector<T> iConnector,Throwable throwable);


    /**
     * 连接关闭的回调
     */
    void onConnectClose(IConnector<T> iConnector);


}
