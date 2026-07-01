package com.po.communication.tcp.client;

import cn.hutool.log.Log;
import cn.hutool.log.LogFactory;
import com.po.communication.tcp.handler.ChannelHandlerAdapterFactory;
import com.po.communication.tcp.handler.CombinationServerHandler;
import com.po.communication.tcp.listener.ListenerProcessor;
import com.po.communication.tcp.listener.ServerListener;
import com.po.communication.tcp.server.IConnectStateManager;
import com.po.context.constant.communication.TcpConnectorState;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;

import java.util.List;

public abstract class ITcpSocketClient<T> extends IConnectStateManager<T> {

    private final Log LOG = LogFactory.get(ITcpSocketClient.class);
    public static final int DEFAULT_MAX_RECONNECT_TIME = 10;
    private int maxReConnectTimes = DEFAULT_MAX_RECONNECT_TIME; //连接失败最大重试次数
    private final String ip; //服务器的ip
    private final int port; //服务器的端口
    private Channel channel;
    private Integer usePort;
    private final NioEventLoopGroup nioEventLoopGroup;
    private final Bootstrap bootstrap;


    public ITcpSocketClient(String ip, int port) {
        this(ip,port,null,10);
    }

    public ITcpSocketClient(String ip, int port, Integer usePort,int maxReConnectTimes) {
        this(ip,port,usePort,maxReConnectTimes,2);
    }

    /**
     *
     * @param ip 连接服务器的ip
     * @param port 连接的服务器的端口
     * @param usePort 自定义客户端端口
     * @param maxReConnectTimes 最大重试次数
     * @param boos netty boos线程数量
     */
    public ITcpSocketClient(String ip, int port, Integer usePort,int maxReConnectTimes,int boos) {
        this.ip = ip;
        this.port = port;
        this.maxReConnectTimes = maxReConnectTimes;
        this.usePort = usePort;
        nioEventLoopGroup = new NioEventLoopGroup(boos);
        bootstrap = new Bootstrap();
    }

    @Override
    public void connect() throws Exception {
        try{
            ready();
            Bootstrap handler = bootstrap.group(nioEventLoopGroup)
                    .channel(NioSocketChannel.class)
                    .option(ChannelOption.SO_KEEPALIVE, true)
                    .handler(new ChannelInitializer<SocketChannel>() {
                        @Override
                        protected void initChannel(SocketChannel ch) throws Exception {
                            ChannelPipeline pipeline = ch.pipeline();
                            for (ChannelHandlerAdapter decoder : getDecoders()) {
                                if(decoder instanceof ChannelHandlerAdapterFactory factory) {
                                    pipeline.addLast(DECODE,factory.provider());
                                }else {
                                    pipeline.addLast(DECODE,decoder);
                                }
                            }
                            for (ChannelHandlerAdapter encoder : getEncoders()) {
                                if(encoder instanceof ChannelHandlerAdapterFactory factory) {
                                    pipeline.addLast(ENCODE,factory.provider());
                                }else {
                                    pipeline.addLast(ENCODE,encoder);
                                }
                            }
                            for (ChannelHandlerAdapter handler : getHandlers()) {
                                if(handler instanceof ChannelHandlerAdapterFactory factory) {
                                    pipeline.addLast(factory.provider());
                                }else {
                                    pipeline.addLast(handler);
                                }
                            }
                        }
                    });
            if(usePort != null)  handler = handler.localAddress(usePort);
            changeConnectStatus(TcpConnectorState.CONNECTING);
            ChannelFuture connect = handler.connect(ip,port).sync();
            boolean connected = connect.isSuccess();
            int reconnectTimes = 0;
            while (!connected && reconnectTimes < maxReConnectTimes){
                try {
                    changeConnectStatus(TcpConnectorState.FAIL);
                    LOG.error("ip:" + ip + ",port:" + port + "连接失败...!!");
                    reconnectTimes++;
                    Thread.sleep(500);
                    LOG.error("失败重连,第:" + reconnectTimes + "次!!!");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                connected = handler.connect(ip,port).sync().isSuccess();
            }
            if(connected){
                channel = connect.channel();
                LOG.info("连接成功!!!!");
                changeConnectStatus(TcpConnectorState.CONNECTED);
                try{
                    startComplete();
                    channel.closeFuture().sync();
                    changeConnectStatus(TcpConnectorState.UN_CONNECTED);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }else{
                startComplete();
                channel = connect.channel();
                channel.close();
            }
        }finally{
            close();
        }
    }

    @Override
    protected void close() {
        nioEventLoopGroup.shutdownGracefully();
        if(channel != null){
            channel.close();
            channel = null;
        }
    }

    @Override
    public void addHandler(ChannelHandlerAdapter handler) {
        if(handler instanceof CombinationServerHandler){
            CombinationServerHandler<T> combinationServerHandler = (CombinationServerHandler<T>) handler;
            combinationServerHandler.setConnector(this);
        }
        super.addHandler(handler);
    }

    public Channel getChannel() {
        return channel;
    }
}
