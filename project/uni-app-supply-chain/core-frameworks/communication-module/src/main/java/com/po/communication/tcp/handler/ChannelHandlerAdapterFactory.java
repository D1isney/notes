package com.po.communication.tcp.handler;

import io.netty.channel.ChannelHandlerAdapter;

/**
 * netty的handler是适配器。有一些特定的handler netty不允许使用@Sharable的注解,
 * 如果多个客户端连接每次都要用新的。为了简化代码,所以可以直接提供工厂的方式来生成。
 */
public abstract class ChannelHandlerAdapterFactory extends ChannelHandlerAdapter {

    public abstract ChannelHandlerAdapter provider();

}
