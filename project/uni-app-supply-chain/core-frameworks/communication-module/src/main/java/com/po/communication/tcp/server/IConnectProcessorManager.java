package com.po.communication.tcp.server;

import com.po.communication.tcp.listener.ServerListener;
import com.po.context.communication.IConnector;
import io.netty.channel.ChannelHandlerAdapter;

import java.util.ArrayList;
import java.util.List;

public abstract class IConnectProcessorManager<T> implements IConnector<T> {

    /**
     * 数据处理的handler
     */
    private final List<ChannelHandlerAdapter> handlers = new ArrayList<>();
    //解码器
    private final List<ChannelHandlerAdapter> decoders = new ArrayList<>();
    //加密
    private final List<ChannelHandlerAdapter> encoders = new ArrayList<>();
    //监听器
    private final List<ServerListener<T>> serverListeners = new ArrayList<>();



    protected void cleanDecoders() {
        getDecoders().clear();
    }
    protected void cleanEncoders() {
        getEncoders().clear();
    }
    protected void cleanHandlers() {
        getHandlers().clear();
    }

    protected void clean(){
        cleanDecoders();
        cleanEncoders();
        cleanHandlers();
    }

    public void addDecoder(ChannelHandlerAdapter handler){
        decoders.add(handler);
    }

    public void removeDecoder(ChannelHandlerAdapter handler){
        decoders.remove(handler);
    }

    public void addEncoder(ChannelHandlerAdapter handler){
        encoders.add(handler);
    }

    public void removeEncoder(ChannelHandlerAdapter handler){
        encoders.remove(handler);
    }

    public void addHandler(ChannelHandlerAdapter handler){
        handlers.add(handler);
    }

    public void removeHandler(ChannelHandlerAdapter handler){
        handlers.remove(handler);
    }

    public List<ChannelHandlerAdapter> getHandlers() {
        return handlers;
    }

    public List<ChannelHandlerAdapter> getDecoders() {
        return decoders;
    }

    public List<ChannelHandlerAdapter> getEncoders() {
        return encoders;
    }

    public List<ServerListener<T>> getServerListeners() {
        return serverListeners;
    }

    public void addServerListener(ServerListener<T> listener){
        serverListeners.add(listener);
    }

    public void removeServerListener(ServerListener<T> listener){
        serverListeners.remove(listener);
    }


}
