package com.po.communication.tcp.server;

import com.po.communication.tcp.handler.CombinationServerHandler;
import com.po.context.common.exception.RRException;
import com.po.context.constant.communication.TcpConnectorState;
import io.netty.channel.ChannelHandlerAdapter;
import io.netty.channel.ChannelId;
import io.netty.channel.group.ChannelGroup;
import io.netty.channel.group.DefaultChannelGroup;
import io.netty.util.concurrent.GlobalEventExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CyclicBarrier;

import static com.po.context.constant.communication.TcpConnectorState.CONNECTED;
import static com.po.context.constant.communication.TcpConnectorState.UN_CONNECTED;

public abstract class AbstractTcpServer<T> extends IServer<T>{


    private static final Logger LOG = LoggerFactory.getLogger(AbstractTcpServer.class);

    private int port = DEFAULT_PORT;

    private final ChannelGroup CLIENTS = new DefaultChannelGroup(GlobalEventExecutor.INSTANCE);

    private final Map<String, ChannelId> CHANNEL_IDs = new ConcurrentHashMap<>();//

    private final CyclicBarrier cyclicBarrier = new CyclicBarrier(2);

    private boolean sync;

    public AbstractTcpServer(int port, ChannelHandlerAdapter handler) {
        super(port, handler);
        this.port = port;
    }

    public AbstractTcpServer(ChannelHandlerAdapter handler) {
        super(DEFAULT_PORT, handler);
    }

    public AbstractTcpServer(int port, CombinationServerHandler<T> handler) {
        super(port, handler);
    }

    public AbstractTcpServer(int port, CombinationServerHandler<T> handler, int boss, int worker, boolean sync) {
        super(port, handler, boss, worker);
        this.port = port;
        this.sync = sync;
    }

    public void start() {
        if(connectStatus().getCode() > UN_CONNECTED.getCode()) return;
        new Thread(() -> {
            do {
                boolean connected = false;
                try {
                    connect();
                    connected = true;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (connected) {
                    changeConnectStatus(CONNECTED);
                } else {
                    changeConnectStatus(TcpConnectorState.FAIL);
                }
            }while (sync);
        }).start();
        if(sync){
            startComplete();
            if(connectStatus() != CONNECTED){
                close();
                throw new RRException("服务启动失败,请查看端口" + port + "是否被占用!");
            }
        }
    }

    @Override
    public void startComplete() {
        try {
            cyclicBarrier.await();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    public ChannelGroup getChannelGroup() {
        return CLIENTS;
    }

    public Map<String, ChannelId> getChannelIds() {
        return CHANNEL_IDs;
    }

    @Override
    protected void ready() {

    }

    @Override
    public void addHandler(ChannelHandlerAdapter handler) {
        if(handler instanceof CombinationServerHandler){
            CombinationServerHandler<T> combinationServerHandler = (CombinationServerHandler<T>) handler;
            combinationServerHandler.setConnector(this);
        }
        super.addHandler(handler);
    }

}
