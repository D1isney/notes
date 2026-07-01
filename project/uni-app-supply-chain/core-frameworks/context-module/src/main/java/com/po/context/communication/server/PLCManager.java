package com.po.context.communication.server;

import com.po.context.communication.PlcInformation;

import java.util.List;
import java.util.Map;

public interface PLCManager {


    /**
     * plc连接的config文件
     * @param plcServerConfigs
     */
    List<PlcInformation> createPlc(List<String> plcServerConfigs);

    PlcInformation createPlc(String plcServerConfig);

    /**
     * 开启所有的plc连接
     */
    Map<String,Boolean> startPlcServers();

    /**
     * 关闭所有的plc连接
     */
    Map<String,Boolean> stopPlcServers();

    /**
     * 启动一个plc
     * @param plcId
     */
    boolean startPlc(String plcId);

    /**
     * 关闭一个plc
     * @param plcId
     */
    boolean stopPlc(String plcId);


}
