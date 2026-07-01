package com.po.communication.tcp.client;

import cn.hutool.log.Log;
import cn.hutool.log.LogFactory;
import com.po.context.communication.convert.MessageConvert;
import com.po.context.constant.communication.TcpConnectorState;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.group.ChannelGroupFuture;

import java.util.Objects;
import java.util.concurrent.CyclicBarrier;

public class StringTcpSocketClient extends ITcpSocketClient<String> {

    private final Log LOG = LogFactory.get(StringTcpSocketClient.class);
    private final CyclicBarrier cyclicBarrier = new CyclicBarrier(2);
    //服务器ip
    private final String ip;
    //服务器端口
    private final int port;
    //消息转换器
    private MessageConvert<String> messageConvert;

    /**
     *
     * @param ip 服务器ip
     * @param port 服务器端口
     * @param messageConvert 消息转换器
     */
    public StringTcpSocketClient(String ip, int port,MessageConvert<String> messageConvert) {
        super(ip, port);
        this.ip = ip;
        this.port = port;
        this.messageConvert = messageConvert;
    }

    public void start(){
        TcpConnectorState state = connectStatus();
        if(state.getCode() > TcpConnectorState.UN_CONNECTED.getCode()){
            return;
        }
        new Thread(()->{
            try{
                connect();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
        try {
            cyclicBarrier.await();
        } catch (Exception e) {
            e.printStackTrace();
        }
        state = connectStatus();
        if(state == TcpConnectorState.CONNECTED){
            LOG.info("服务:" + ip + ":" + port + "连接成功!!!!");
        }else {
            close();
            throw new RuntimeException("与设备连接失败!!!");
        }

    }


    @Override
    protected void startComplete() {
        try {
            cyclicBarrier.await();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void ready() {

    }

    @Override
    public boolean send(String data) {
        TcpConnectorState tcpConnectorState = connectStatus();
        Channel channel = getChannel();
        if(!TcpConnectorState.CONNECTED.equals(tcpConnectorState) || Objects.isNull(channel)){
            LOG.warn("tcp client unconnected!");
            return false;
        }
        byte[] deserialize = messageConvert.deserialize(data);
        ByteBuf byteBuf = channel.alloc().buffer().writeBytes(deserialize);
        ChannelFuture future = channel.writeAndFlush(byteBuf);
        try {
            ChannelFuture sync = future.sync();
            boolean success = sync.isSuccess();
            if (success) {
                LOG.info("发送消息成功,发送的数据为:{}", data);
            } else {
                LOG.error("发送消息失败,发送的数据为:{}", data,future.cause());
            }
            return success;
        } catch (InterruptedException e) {
            e.printStackTrace();
            return false;
        }
    }


}
