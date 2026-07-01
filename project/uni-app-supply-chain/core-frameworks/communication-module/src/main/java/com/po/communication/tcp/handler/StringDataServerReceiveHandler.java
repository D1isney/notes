package com.po.communication.tcp.handler;

import cn.hutool.core.collection.CollUtil;
import com.po.communication.tcp.listener.ListenerProcessor;
import com.po.communication.tcp.listener.ServerListener;
import com.po.communication.tcp.server.AbstractTcpServer;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 服务器消息处理
 */
public class StringDataServerReceiveHandler extends CombinationServerHandler<String> {

    private final static Logger LOG = LoggerFactory.getLogger(StringDataServerReceiveHandler.class.getName());

    private final List<ServerListener<String>> listeners = new ArrayList<>();


    public StringDataServerReceiveHandler(List<ServerListener<String>> listeners) {
        super();
        if(!CollUtil.isNotEmpty(listeners)) this.listeners.addAll(listeners);
    }

    public StringDataServerReceiveHandler(ServerListener<String> listener) {
        super();
        if(Objects.nonNull(listener)) this.listeners.add(listener);
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        super.channelActive(ctx);
        Channel channel = ctx.channel();
        AbstractTcpServer<String> connector = (AbstractTcpServer<String>) getConnector();
        (connector).getChannelGroup().add(channel);
        connector.getChannelIds().put(channel.id().toString(),channel.id());
    }



    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        super.exceptionCaught(ctx, cause);
        cause.printStackTrace();
        AbstractTcpServer<String> connector = (AbstractTcpServer<String>) getConnector();
        connector.getChannelGroup().remove(ctx.channel());
        connector.getChannelIds().remove(ctx.channel().id().toString());
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        super.channelInactive(ctx);
        Channel channel = ctx.channel();
        super.channelInactive(ctx);
        InetSocketAddress socketAddress = (InetSocketAddress) channel.remoteAddress();
        String hostAddress = socketAddress.getAddress().getHostAddress();
        LOG.info("IP为：{}的客户端掉线了",hostAddress);
    }


    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) throws Exception {
        try {
            AbstractTcpServer<String> connector = (AbstractTcpServer<String>) getConnector();
            ListenerProcessor.processOnReceive(listeners,msg,connector);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
