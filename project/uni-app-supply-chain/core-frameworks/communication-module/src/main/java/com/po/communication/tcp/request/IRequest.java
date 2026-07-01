package com.po.communication.tcp.request;

import java.util.concurrent.TimeUnit;

public interface IRequest<T> {


    /**
     *
     * @param t 要发送的数据
     * @param sync 是否同步等待
     */
    boolean sendMessage(T t,boolean sync);

    /**
     *
     * @param t 要发送的数据
     * @param sync 是否等待
     * @param time 等待时长
     * @param timeUnit 等待时长单位
     *
     */
    boolean sendMessage(T t, boolean sync,long time, TimeUnit timeUnit);


}
