package com.po.context.communication.processor;

import java.io.Serializable;

public interface Command<R> {

    /**
     * 消息类型
     * @return
     */
    String type();

    /**
     * 数据
     * @return
     */
    R data();

    /**
     * 当前消息的标识
     * @return
     */
    Serializable identifier();

}