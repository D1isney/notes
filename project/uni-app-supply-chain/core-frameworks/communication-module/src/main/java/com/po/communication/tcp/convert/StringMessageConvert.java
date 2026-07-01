package com.po.communication.tcp.convert;

import cn.hutool.core.util.StrUtil;
import com.po.context.constant.CharacterConstants;
import com.po.context.communication.convert.MessageConvert;
import io.netty.buffer.ByteBuf;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class StringMessageConvert implements MessageConvert<String> {

    @Override
    public String convert(ByteBuf data) {
        return "";
    }

    @Override
    public byte[] deserialize(String data) {
        if(StrUtil.isEmpty(data) || StrUtil.isBlankIfStr(data)){
            throw new RuntimeException("数据不能为空或者空字符串!");
        }
        List<Byte> list = new ArrayList<>();
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        for (byte b : bytes) {
            if (CharacterConstants.END_SYMBOL_R != b && CharacterConstants.END_SYMBOL_N != b) {
                list.add(b);
            }
        }
        list.add((byte)CharacterConstants.END_SYMBOL_R);
        list.add((byte)CharacterConstants.END_SYMBOL_N);
        byte[] r = new byte[list.size() + 2];
        for (int i = 0; i < list.size(); i++) {
            r[i] = list.get(i);
        }
        return r;
    }
}
