package com.po.context.config.thread;

import cn.hutool.core.util.StrUtil;
import com.po.context.common.utils.AssertUtil;

import java.util.Objects;

/**
 * 后台线程的配置参数
 *
 */
public class ConcurrentThreadProperties {
    /**
     * 核心线程数量
     */
    private int corePoolSize;

    /**
     * 最大线程数
     */
    private Integer maxPoolSize;

    /**
     * 队列最大长度
     */
    private Integer queueCapacity;
    /**
     * 线程保活时间
     */
    private Integer keepAliveSeconds;
    /**
     * 线程名称前缀
     */
    private String prefixName;

    public ConcurrentThreadProperties(String prefixName) {
        AssertUtil.isNull(prefixName, "prefixName must not be null!");
        AssertUtil.isEmpty(prefixName, "prefixName must not be empty!");
        AssertUtil.isTrue(StrUtil.isBlank(prefixName), "prefixName must not be blank!");
        this.prefixName = prefixName;
    }

    public int getCorePoolSize() {
        return corePoolSize < 1 ? (Runtime.getRuntime().availableProcessors() * 2 ) / 3 : corePoolSize;
    }

    public void setCorePoolSize(int corePoolSize) {
        this.corePoolSize = corePoolSize;
    }

    public Integer getMaxPoolSize() {
        if(Objects.isNull(maxPoolSize) || maxPoolSize < 0) {
            return getCorePoolSize();
        }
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
