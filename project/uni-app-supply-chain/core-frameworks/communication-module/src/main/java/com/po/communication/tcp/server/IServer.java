package com.po.communication.tcp.server;

import com.po.communication.tcp.handler.ChannelHandlerAdapterFactory;
import com.po.communication.tcp.handler.CombinationServerHandler;
import com.po.context.common.utils.AssertUtil;
import com.po.context.constant.communication.TcpConnectorState;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class IServer<T> extends IConnectStateManager<T> {

    private static final Logger LOG = LoggerFactory.getLogger(IServer.class.getName());
    private ServerChannel serverChannel;
    private final int port;
    private int boss = 2;
    private int worker = 0;

    public IServer(int port,ChannelHandlerAdapter handler) {
       this(port,handler,2,0);
    }

    public IServer(int port,ChannelHandlerAdapter handler,int boss, int worker) {
        AssertUtil.isNull(handler, "handler not null!");
        getHandlers().add(handler);
        this.port = port;
        this.boss = boss;
        this.worker = worker;
    }

    public IServer(int port, CombinationServerHandler<T> handler) {
        this(port,handler,2,0);
    }

    public IServer(int port, CombinationServerHandler<T> handler,int boss, int worker) {
        AssertUtil.isNull(handler, "handler not null!");
        handler.setConnector(this);
        getHandlers().add(handler);
        this.port = port;
        this.boss = boss;
        this.worker = worker;
    }



    @Override
    public void connect() throws InterruptedException {
        doConnect();
    }

    protected void doConnect() throws InterruptedException {
        validate();
        EventLoopGroup bossGroup = new NioEventLoopGroup(boss);
        EventLoopGroup workerGroup = new NioEventLoopGroup(worker);
        try {
            ready();
            ServerBootstrap b = new ServerBootstrap();
            b.group(bossGroup,workerGroup)
                    .channel(NioServerSocketChannel.class)
                    .handler(new LoggingHandler(LogLevel.INFO))
                    .childHandler(new ChannelInitializer<SocketChannel>() {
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
            // 绑定端口，并同步等待成功，即启动服务端
            ChannelFuture f = b.bind(port);
            // 监听服务端关闭，并阻塞等待
            LOG.info("Server started on port {}", port);
            Channel serverChannel = f.channel();
            startComplete();
            changeConnectStatus(TcpConnectorState.CONNECTED);
            LOG.info("Server started on port {} success!", port);
            serverChannel.closeFuture().sync();
            LOG.info("Server stopped");
        } finally {
            // 优雅关闭两个 EventLoopGroup 对象
            bossGroup.shutdownGracefully();
            workerGroup.shutdownGracefully();
            close();
        }
    }


    private void validate(){
        if(getHandlers().isEmpty()){
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("handler 不能为空!");
            LOG.error("No handler found!",illegalArgumentException);
            throw illegalArgumentException;
        }
    }

    @Override
    public void close(){
        if(serverChannel != null){
            serverChannel.close();
        }
        clean();
    }

}
