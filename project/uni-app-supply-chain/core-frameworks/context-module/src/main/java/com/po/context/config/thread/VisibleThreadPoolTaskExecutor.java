package com.po.context.config.thread;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.util.concurrent.ListenableFuture;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 可见线程池任务执行器，用于扩展ThreadPoolTaskExecutor并添加执行日志。
 * <p>
 * 该类继承了ThreadPoolTaskExecutor，并重写了其execute和submit方法，以便在执行任务时记录日志。
 * 日志包括线程池名前缀、执行的方法名、任务数量、完成任务数量、活跃线程数和队列长度。
 * 这些信息有助于监控线程池的状态和性能。
 * </p>
 * <p>
 * 该类使用Logger记录日志，通过log方法输出线程池的执行信息。
 * </p>
 *
 * @see ThreadPoolTaskExecutor
 * @see Logger
 * @see ThreadPoolExecutor
 */
public class VisibleThreadPoolTaskExecutor extends ThreadPoolTaskExecutor {

    private static final Logger log = LoggerFactory.getLogger(VisibleThreadPoolTaskExecutor.class);

    private static final long serialVersionUID = 4065232330948855081L;

    /**
     * 记录线程池执行日志。
     *
     * @param method 执行的方法名
     */
    private void log(String method) {
        ThreadPoolExecutor threadPoolExecutor = getThreadPoolExecutor();

        log.info("线程池：{}, 执行方法：{}, 任务数量 [{}], 完成任务数量 [{}], 活跃线程数 [{}], 队列长度 [{}]",
                this.getThreadNamePrefix(),
                method,
                threadPoolExecutor.getTaskCount(),
                threadPoolExecutor.getCompletedTaskCount(),
                threadPoolExecutor.getActiveCount(),
                threadPoolExecutor.getQueue().size());
    }

    /**
     * 执行任务并记录日志。
     *
     * @param task 需要执行的任务
     */
    @Override
    public void execute(Runnable task) {
        log("execute");
        super.execute(task);
    }

    /**
     * 提交任务并记录日志。
     *
     * @param task 需要提交的任务
     * @return 提交任务的结果
     */
    @Override
    public Future<?> submit(Runnable task) {
        log("submit");
        return super.submit(task);
    }

    /**
     * 提交任务并记录日志。
     *
     * @param task 需要提交的任务
     * @return 提交任务的结果
     */
    @Override
    public <T> Future<T> submit(Callable<T> task) {
        log("submit");
        return super.submit(task);
    }

    /**
     * 提交任务并记录日志。
     *
     * @param task 需要提交的任务
     * @return 提交任务的结果
     */
    @Override
    public ListenableFuture<?> submitListenable(Runnable task) {
        log("submitListenable");
        return super.submitListenable(task);
    }

    /**
     * 提交任务并记录日志。
     *
     * @param task 需要提交的任务
     * @return 提交任务的结果
     */
    @Override
    public <T> ListenableFuture<T> submitListenable(Callable<T> task) {
        log("submitListenable");
        return super.submitListenable(task);
    }
}