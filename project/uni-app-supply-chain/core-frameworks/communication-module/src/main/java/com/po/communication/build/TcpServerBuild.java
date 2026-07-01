package com.po.communication.build;

import com.po.communication.tcp.handler.CombinationServerHandler;
import com.po.communication.tcp.server.ITcpServer;
import com.po.context.communication.convert.MessageConvert;

public class TcpServerBuild<T> {

    private CombinationServerHandler<T> combinationServerHandler;
    private int port;
    private Integer usePort;
    private int maxReConnectTimes = 10;
    private int boos = 1;
    private int workers = 1;
    private MessageConvert<T> convert;

    public static <T> TcpServerBuild<T> create() {
        return new TcpServerBuild<>();
    }

    public TcpServerBuild<T> serverHandler(CombinationServerHandler<T> combinationServerHandler) {
        this.combinationServerHandler = combinationServerHandler;
        return this;
    }
    public TcpServerBuild<T> port(int port) {
        this.port = port;
        return this;
    }

    public TcpServerBuild<T> usePort(int usePort) {
        this.usePort = usePort;
        return this;
    }

    public TcpServerBuild<T> maxReConnectTimes(int maxReConnectTimes) {
        this.maxReConnectTimes = maxReConnectTimes;
        return this;
    }

    public TcpServerBuild<T> boos(int boos) {
        this.boos = boos;
        return this;
    }

    public TcpServerBuild<T> worker(int workers) {
        this.workers = workers;
        return this;
    }

    public TcpServerBuild<T> convert(MessageConvert<T> convert) {
        this.convert = convert;
        return this;
    }


    public ITcpServer<T> build(){
        return doBuild(combinationServerHandler, port, usePort, maxReConnectTimes, boos, workers,convert);
    }


    protected ITcpServer<T> doBuild(CombinationServerHandler<T> combinationServerHandler, int port, Integer usePort, int maxReConnectTimes, int boos, int workers,MessageConvert<T> convert) {
        ITcpServer<T> tiTcpServer = new ITcpServer<T>(port,combinationServerHandler,convert);
        return tiTcpServer;
    }





}
