package com.po.context.config.thread;

import jakarta.annotation.Resource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 线程池配置类，用于定义和注册线程池相关的Bean。
 * <p>
 * 该类通过Spring的@Configuration注解定义了一个配置类，用于初始化和配置线程池的相关设置。
 * 它创建了两个线程池Bean，一个是普通的线程池，另一个是可见线程池（VisibleThreadPoolTaskExecutor），
 * 两者都使用了{@link ContextCopyingDecorator}来保持请求上下文。
 * </p>
 * <p>
 * 线程池的参数通过{@link ThreadPoolProperties}类注入，包括核心线程数、最大线程数、队列容量、
 * 线程存活时间、线程名前缀等。
 * </p>
 * <p>
 * 该配置类还启用了异步执行能力，通过{@link EnableAsync}注解。
 * </p>
 *
 * @see EnableAsync
 * @see ThreadPoolProperties
 * @see ThreadPoolTaskExecutor
 * @see VisibleThreadPoolTaskExecutor
 * @see ContextCopyingDecorator
 */
public class ThreadPoolConfig {


    /**
     * 创建并配置普通线程池Bean。
     *
     * @return 配置好的线程池实例
     */
    @Bean("taskExecutor")
    public Executor taskExecutor() {
        ThreadPoolProperties threadPoolProperties = commonThreadPoolProperties();
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(threadPoolProperties.getCorePoolSize());
        executor.setMaxPoolSize(threadPoolProperties.getMaxPoolSize());
        executor.setQueueCapacity(threadPoolProperties.getQueueCapacity());
        executor.setKeepAliveSeconds(threadPoolProperties.getKeepAliveSeconds());
        executor.setThreadNamePrefix(threadPoolProperties.getPrefixName());
        executor.setTaskDecorator(new ContextCopyingDecorator());
        // 设置线程池关闭时等待所有任务完成
        executor.setWaitForTasksToCompleteOnShutdown(true);
        // 设置拒绝策略
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        return executor;
    }

    /**
     * 创建并配置可见线程池Bean。
     *
     * @return 配置好的可见线程池实例
     */
    @Bean("visibleTaskExecutor")
    public Executor visibleTaskExecutor() {
        ThreadPoolProperties threadPoolProperties = commonThreadPoolProperties();
        // 使用VisibleThreadPoolTaskExecutor作为类
        ThreadPoolTaskExecutor executor = new VisibleThreadPoolTaskExecutor();
        executor.setCorePoolSize(threadPoolProperties.getCorePoolSize());
        executor.setMaxPoolSize(threadPoolProperties.getMaxPoolSize());
        executor.setQueueCapacity(threadPoolProperties.getQueueCapacity());
        executor.setKeepAliveSeconds(threadPoolProperties.getKeepAliveSeconds());
        executor.setThreadNamePrefix(threadPoolProperties.getPrefixName());
        executor.setTaskDecorator(new ContextCopyingDecorator());
        // 设置线程池关闭时等待所有任务完成
        executor.setWaitForTasksToCompleteOnShutdown(true);
        // 设置拒绝策略
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        return executor;
    }

    @Bean
    @ConfigurationProperties("com.po.common.thread")
    public ThreadPoolProperties commonThreadPoolProperties() {
        return new ThreadPoolProperties();
    }

}