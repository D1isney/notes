package com.po.communication.tcp.convert.decode;

import com.po.context.constant.CharacterConstants;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

public class StringMessageDecoder extends ByteToMessageDecoder {

    private static final Logger LOG = LoggerFactory.getLogger(StringMessageDecoder.class);

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        try {
            List<String> decoder = decoder(in);
            LOG.info("decode client message :{}" , decoder);
            if(!decoder.isEmpty()) out.addAll(decoder);
        }catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }

    private List<String> decoder(ByteBuf msg){
        List<String> list = new ArrayList<>();
        byte[] bytes = ByteBufUtil.getBytes(msg);
        String strMsg = new String(bytes, Charset.defaultCharset());
        StringBuilder stringBuilder = new StringBuilder();
        int readIndex = 0;
        for(int i = 0,length = strMsg.length(); i < length ; i ++){
            char c = strMsg.charAt(i);
            if(c == CharacterConstants.END_SYMBOL_R && (i + 1) < length && strMsg.charAt(i + 1) == CharacterConstants.END_SYMBOL_N){
                String string = stringBuilder.toString();
                list.add(string);
                readIndex += string.getBytes().length + 2;
                stringBuilder = new StringBuilder();
                i ++;
            }else {
                stringBuilder.append(c);
            }
        }
        if(readIndex == 0){
            msg.resetReaderIndex();
        }else {
            msg.skipBytes(readIndex);
            msg.markReaderIndex();
        }
        return list;
    }
}
