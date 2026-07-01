package com.po.context.config.thread;

import org.springframework.core.task.TaskDecorator;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

/**
 * 请求上下文复制装饰器，用于在任务执行期间保持当前请求上下文。
 * <p>
 * 该类实现了TaskDecorator接口，用于装饰任务（Runnable），以确保在任务执行期间，
 * 请求上下文（RequestAttributes）被正确地设置和重置。
 * 这在异步处理或任务调度中非常有用，可以确保请求上下文在任务执行过程中保持不变。
 * </p>
 * <p>
 * 该装饰器通过在任务执行前后手动设置和重置请求上下文，来实现请求上下文的复制。
 * </p>
 *
 * @see TaskDecorator
 * @see RequestContextHolder
 */
public class ContextCopyingDecorator implements TaskDecorator {

    /**
     * 装饰任务，以保持当前请求上下文。
     *
     * @param runnable 需要装饰的任务
     * @return 装饰后的任务
     */
    @Override
    public Runnable decorate(Runnable runnable) {
        // 获取当前请求上下文

        return () -> {
            try {
                RequestAttributes context = RequestContextHolder.currentRequestAttributes();
                // 在任务执行前设置请求上下文
                RequestContextHolder.setRequestAttributes(context);
                runnable.run();
            } finally {
                // 任务执行后重置请求上下文
                RequestContextHolder.resetRequestAttributes();
            }
        };
    }
}