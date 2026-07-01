package com.po.cache.aspect;

import com.po.context.annotation.limit.RateLimiter;
import com.po.context.annotation.limit.LimitType;
import com.po.context.constant.cache.RateLimitErrorType;
import com.po.context.common.exception.RRException;
import com.po.context.cache.limit.RateLimiterStorage;
import com.po.context.common.utils.IpUtil;
import com.po.context.common.utils.ResponseUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 速率限制切面类，用于实现基于注解的速率限制功能。
 * <p>
 * 该类通过拦截方法调用，检查请求是否超过了定义的速率限制。
 * 如果请求超过了限制，将返回错误信息。
 * <p>
 * 速率限制的配置通过{@link RateLimiter}注解进行定义，包括时间窗口、请求次数和时间单位。
 * 组合键的生成基于注解的配置和请求的上下文信息。
 *
 * @see RateLimiter
 * @see RateLimiterStorage
 * @see RateLimitErrorType
 * @see IpUtil
 * @see ResponseUtil
 * @see RRException
 */
@Aspect
public class RateLimiterAspect {

    /**
     * 注入的速率限制存储组件，用于存储和检查请求计数。
     */
    @Resource
    private RateLimiterStorage rateLimiterStorage;

    /**
     * 在方法执行前进行速率限制检查。
     * <p>
     * 如果请求超过了速率限制，将返回错误信息。
     *
     * @param point 拦截点
     * @param rateLimiter 速率限制注解
     */
    @Before("@annotation(rateLimiter)")
    public void doBefore(JoinPoint point, RateLimiter rateLimiter) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        assert attributes != null;
        assert attributes.getResponse() != null;
        int time = rateLimiter.time();
        int count = rateLimiter.count();
        TimeUnit timeUnit = rateLimiter.timeUnit();
        String combineKey = getCombineKey(rateLimiter, point);
        try {
            AtomicInteger requestCount = rateLimiterStorage.getRequestCount(combineKey, time, timeUnit);
            if (requestCount.getAndIncrement() > count) {
                ResponseUtil.writeErrMsg(attributes.getResponse(), RateLimitErrorType.QUOTA_EXCEEDED);
            }
        } catch (Exception e) {
            throw new RRException(RateLimitErrorType.SERVICE_UNAVAILABLE);
        }
    }

    /**
     * 生成速率限制的组合键。
     * <p>
     * 组合键基于请求的IP地址、类名和方法名生成。
     *
     * @param rateLimiter 速率限制注解
     * @param point 拦截点
     * @return 组合键字符串
     */
    public String getCombineKey(RateLimiter rateLimiter, JoinPoint point) {
        StringBuilder stringBuffer = new StringBuilder();
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        assert attributes != null;
        // 获取request
        HttpServletRequest request = attributes.getRequest();
        if (rateLimiter.limitType() == LimitType.IP) {
            String remoteIp = IpUtil.getIpAddr(request);
            stringBuffer.append(remoteIp).append("-");
        }
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();
        Class<?> targetClass = method.getDeclaringClass();
        stringBuffer.append(targetClass.getName()).append("-").append(method.getName());
        return stringBuffer.toString();
    }
}