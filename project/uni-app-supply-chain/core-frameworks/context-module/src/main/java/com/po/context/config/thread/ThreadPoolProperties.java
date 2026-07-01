package com.po.context.config.thread;

public class ThreadPoolProperties {

    /**
     * 核心线程数量
     */
    private Integer corePoolSize;

    /**
     * 核心线程数
     */
    private Integer maxPoolSize;

    /**
     * 最大线程数
     */
    private Integer queueCapacity;
    /**
     * 队列容量
     */
    private Integer keepAliveSeconds;
    /**
     * 保持活动秒数
     */
    private String prefixName;


    public Integer getCorePoolSize() {
        return corePoolSize;
    }

    public void setCorePoolSize(Integer corePoolSize) {
        this.corePoolSize = corePoolSize;
    }

    public Integer getMaxPoolSize() {
        return maxPoolSize;
    }

    public void setMaxPoolSize(Integer maxPoolSize) {
        this.maxPoolSize = maxPoolSize;
    }

    public Integer getQueueCapacity() {
        return queueCapacity;
    }

    public void setQueueCapacity(Integer queueCapacity) {
        this.queueCapacity = queueCapacity;
    }

    public Integer getKeepAliveSeconds() {
        return keepAliveSeconds;
    }

    public void setKeepAliveSeconds(Integer keepAliveSeconds) {
        this.keepAliveSeconds = keepAliveSeconds;
    }

    public String getPrefixName() {
        return prefixName;
    }

    public void setPrefixName(String prefixName) {
        this.prefixName = prefixName;
    }
}
