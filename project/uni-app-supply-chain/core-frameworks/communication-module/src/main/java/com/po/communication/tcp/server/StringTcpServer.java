package com.po.communication.tcp.server;

import cn.hutool.core.util.StrUtil;
import com.po.communication.tcp.handler.CombinationServerHandler;
import com.po.context.constant.CharacterConstants;
import com.po.context.common.utils.AssertUtil;
import com.po.context.constant.communication.TcpConnectorState;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerAdapter;
import io.netty.channel.group.ChannelGroupFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StringTcpServer extends AbstractTcpServer<String>{

    private static final Logger LOG = LoggerFactory.getLogger(StringTcpServer.class);

    public StringTcpServer(int port, ChannelHandlerAdapter handler) {
        super(port, handler);
    }

    public StringTcpServer(ChannelHandlerAdapter handler) {
        super(DEFAULT_PORT, handler);
    }

    public StringTcpServer(CombinationServerHandler<String> combinationServerHandler) {
        super(combinationServerHandler);
    }





    @Override
    public boolean send(String data) {
        TcpConnectorState state = connectStatus();
        if(!TcpConnectorState.CONNECTED.equals(state)){
            LOG.warn("unconnected can't send data!");
            return false;
        }
        AssertUtil.isTrue(StrUtil.isEmptyIfStr(data) || StrUtil.isBlankIfStr(data),"send data is not null or empty!");
        if(!data.endsWith(CharacterConstants.NEW_LINE_TAB)) data += CharacterConstants.NEW_LINE_TAB;
        byte[] bytes = data.getBytes();
        ByteBuf buf = Unpooled.wrappedBuffer(bytes);
        ChannelGroupFuture future = getChannelGroup().writeAndFlush(buf);
        try {
            ChannelGroupFuture sync = future.sync();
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
