package com.po.context.common.aspect;

import com.alibaba.fastjson.JSON;
import com.po.context.annotation.encrypt.Encrypt;
import com.po.context.domain.vo.R;
import com.po.context.common.enums.AlgorithmErrorEnum;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.properties.EncryptProperties;
import com.po.context.common.strategy.EncryptStrategyFactory;
import com.po.context.strategy.encrypt.EncryptStrategy;
import jakarta.annotation.Resource;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;


/**
 * 切面加密类，用于在方法执行后进行加密操作。
 * <p>
 * 该类使用AOP（面向切面编程）技术，在方法执行后自动进行加密操作。
 * 它通过@Encrypt注解来识别需要加密的方法或类，并使用指定的加密算法进行加密。
 * </p>
 * <p>
 * 主要功能包括：
 * <ul>
 *     <li>定义切点：通过{@link #pointcut()}方法定义需要加密的切点。</li>
 *     <li>环绕切面：通过{@link #around(ProceedingJoinPoint)}方法在方法执行后进行加密操作。</li>
 * </ul>
 * </p>
 *
 * @see Encrypt
 * @see EncryptProperties
 * @see EncryptStrategyFactory
 * @see RRException
 * @see ResultEnum
 * @see AlgorithmErrorEnum
 */
public class EncryptAspect {

    private static final Logger log = LoggerFactory.getLogger(EncryptAspect.class);

    @Resource
    private EncryptProperties algorithmProperties;
    @Resource
    private EncryptStrategyFactory algorithmStrategyFactory;

    /**
     * 定义切点，使用了@Encrypt注解的类或使用了@Encrypt注解的方法。
     */
    @Pointcut("@within(com.po.context.annotation.encrypt.Encrypt) || @annotation(com.po.context.annotation.encrypt.Encrypt)")
    public void pointcut() {
    }

    /**
     * 环绕切面，用于在方法执行后进行加密操作。
     *
     * @param point 切点
     * @return 加密后的结果
     * @throws Throwable 可能抛出的异常
     */
    @Around("pointcut()")
    public R<?> around(ProceedingJoinPoint point) {
        if (!algorithmProperties.isEnable()) {
            try {
                return (R<?>) point.proceed();
            } catch (Throwable throwable) {
                throw new RRException(ResultEnum.DEFAULT_ERROR);
            }
        }
        // 获取被代理方法参数
        Object[] args = point.getArgs();
        // 获取被代理对象
        Object target = point.getTarget();
        // 获取通知签名
        MethodSignature signature = (MethodSignature) point.getSignature();
        R<?> result = new R<>();
        try {
            EncryptStrategy algorithmStrategy = algorithmStrategyFactory.getStrategyWithType(algorithmProperties.getAlgorithm());
            R<?> noEncryptResult = (R<?>) point.proceed(args);
            // 获取被代理方法
            Method pointMethod = target.getClass().getMethod(signature.getName(), signature.getParameterTypes());
            // 获取被代理方法上面的注解@Encrypt
            Encrypt encrypt = pointMethod.getAnnotation(Encrypt.class);
            // 被代理方法上没有，则说明@Encrypt注解在被代理类上
            if (encrypt == null) {
                encrypt = target.getClass().getAnnotation(Encrypt.class);
            }
            if (encrypt != null) {
                // 获取返回值json字符串
                String jsonString = JSON.toJSONString(noEncryptResult.getData());
                log.info("执行加密返回");
                // 加密
                String encryptBase64 = algorithmStrategy.encrypt(jsonString);
                result = new R<>(ResultEnum.REQUEST_SUCCESS.getCode(), ResultEnum.REQUEST_SUCCESS.getMsg(), encryptBase64);
            }
        } catch (Throwable throwable) {
            log.error("error:{}", throwable.getMessage());
            throw new RRException(AlgorithmErrorEnum.ENCRYPTION_ERROR);
        }
        return result;
    }
}