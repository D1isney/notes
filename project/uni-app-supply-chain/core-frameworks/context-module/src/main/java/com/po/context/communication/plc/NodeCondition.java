package com.po.context.communication.plc;

public interface NodeCondition {

    /**
     * node 节点
     * @return
     */
    Node node();

    /**
     * 监控的参数
     * 如果返回的是null。则不触发。
     * @return
     */
    Object monitorValue();

    /**
     * 如果返回true。那么当值发生改变时就触发。
     * 如果返回false,则监控对应的monitorValue。node.value() == monitorValue() 时触发。
     * @return
     */
    boolean monitorOnChange();

}
