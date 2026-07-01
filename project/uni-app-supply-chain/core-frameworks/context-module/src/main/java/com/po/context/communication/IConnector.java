package com.po.context.communication;

import com.po.context.constant.communication.TcpConnectorState;

public interface IConnector<T> {

    int DEFAULT_PORT = 9876;

    String ENCODE = "encode";

    String DECODE = "decode";

    boolean send(T data);

    void connect() throws Exception;

    TcpConnectorState connectStatus();

    boolean isConnected();

    void changeConnectStatus(TcpConnectorState status);

}
