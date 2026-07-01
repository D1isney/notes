package com.po.context.common.properties;

import java.util.List;

/**
 * 配置类用于读取libreoffice相关的配置参数。
 */
public class LibreOfficeOfficeConfig {

    /**
     * 是否启动
     */
    private boolean enable;

    /**
     * LibreOffice安装目录。
     */
    private String libreOfficeHome;

    /**
     * 可用的端口号列表。
     */
    private List<Integer> portNumbers;

    /**
     * 每个进程允许的最大任务数。
     */
    private int maxTasksPerProcess;

    /**
     * 任务执行的超时时间（毫秒）。
     */
    private long taskExecutionTimeout;

    /**
     * 任务队列的超时时间（毫秒）。
     */
    private long taskQueueTimeout;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getLibreOfficeHome() {
        return libreOfficeHome;
    }

    public void setLibreOfficeHome(String libreOfficeHome) {
        this.libreOfficeHome = libreOfficeHome;
    }

    public List<Integer> getPortNumbers() {
        return portNumbers;
    }

    public void setPortNumbers(List<Integer> portNumbers) {
        this.portNumbers = portNumbers;
    }

    public int getMaxTasksPerProcess() {
        return maxTasksPerProcess;
    }

    public void setMaxTasksPerProcess(int maxTasksPerProcess) {
        this.maxTasksPerProcess = maxTasksPerProcess;
    }

    public long getTaskExecutionTimeout() {
        return taskExecutionTimeout;
    }

    public void setTaskExecutionTimeout(long taskExecutionTimeout) {
        this.taskExecutionTimeout = taskExecutionTimeout;
    }

    public long getTaskQueueTimeout() {
        return taskQueueTimeout;
    }

    public void setTaskQueueTimeout(long taskQueueTimeout) {
        this.taskQueueTimeout = taskQueueTimeout;
    }
}