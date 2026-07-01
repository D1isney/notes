package com.po.context.communication.convert;

import io.netty.buffer.ByteBuf;

public interface MessageConvert<T> {

    /**
     * 将socket传进来的数据转换成对应的数据
     * @param data
     * @return
     */
    T convert(ByteBuf data);

    /**
     * 将要发送的数据序列化
     * @param data
     * @return
     */
    byte[] deserialize(T data);

}
