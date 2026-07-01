package com.po.context.common.aspect;


import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.po.context.annotation.encrypt.Decrypt;
import com.po.context.domain.vo.R;
import com.po.context.common.enums.AlgorithmErrorEnum;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.properties.EncryptProperties;
import com.po.context.common.strategy.EncryptStrategyFactory;
import com.po.context.common.utils.SpringContextProvider;
import com.po.context.strategy.encrypt.EncryptStrategy;
import jakarta.annotation.PostConstruct;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/**
 * 切面解密类，用于在方法执行前后进行解密操作。
 * <p>
 * 该类使用AOP（面向切面编程）技术，在方法执行前后自动进行解密操作。
 * 它通过@Decrypt注解来识别需要解密的方法或类，并使用指定的解密算法进行解密。
 * </p>
 * <p>
 * 主要功能包括：
 * <ul>
 *     <li>初始化：通过{@link #init()}方法初始化解密所需的属性和工厂。</li>
 *     <li>定义切点：通过{@link #pointcut()}方法定义需要解密的切点。</li>
 *     <li>环绕切面：通过{@link #around(ProceedingJoinPoint)}方法在方法执行前后进行解密操作。</li>
 *     <li>异常通知：通过{@link #doException(Throwable)}方法处理解密过程中发生的异常。</li>
 * </ul>
 * </p>
 *
 * @see Decrypt
 * @see EncryptProperties
 * @see EncryptStrategyFactory
 * @see RRException
 * @see ResultEnum
 */
public class DecryptAspect {

    private static final Logger log = LoggerFactory.getLogger(DecryptAspect.class);
    private EncryptProperties encryptProperties;
    private EncryptStrategyFactory encryptStrategyFactory;

    /**
     * 初始化方法，用于获取解密所需的属性和工厂。
     */
    @PostConstruct
    public void init() {
        encryptStrategyFactory = SpringContextProvider.getBean(EncryptStrategyFactory.class);
        encryptProperties = SpringContextProvider.getBean(EncryptProperties.class);
    }

    /**
     * 定义切点，使用了@Decrypt注解的类或使用了@Decrypt注解的方法。
     */
    @Pointcut("@within(com.po.context.annotation.encrypt.Decrypt) || @annotation(com.po.context.annotation.encrypt.Decrypt)")
    public void pointcut(){}

    /**
     * 环绕切面，用于在方法执行前后进行解密操作。
     *
     * @param point 切点
     * @return 方法执行结果
     * @throws Throwable 可能抛出的异常
     */
    @Around("pointcut()")
    public R<?> around(ProceedingJoinPoint point){
        if (!encryptProperties.isEnable()) {
            try {
                return (R<?>) point.proceed();
            } catch (Throwable throwable) {
                throw new RRException(ResultEnum.DEFAULT_ERROR);
            }
        }
        R<?>  result = null;
        // 获取被代理方法参数
        Object[] args = point.getArgs();
        // 获取被代理对象
        Object target = point.getTarget();

        // 获取通知签名
        MethodSignature signature = (MethodSignature )point.getSignature();

        try {
            // 获取被代理方法
            Method pointMethod = target.getClass().getMethod(signature.getName(), signature.getParameterTypes());
            // 获取被代理方法上面的注解@Decrypt
            Decrypt decrypt = pointMethod.getAnnotation(Decrypt.class);
            // 被代理方法上没有，则说明@Decrypt注解在被代理类上
            if(decrypt==null){
                decrypt = target.getClass().getAnnotation(Decrypt.class);
            }
            if(decrypt!=null){
                EncryptStrategy algorithmStrategy = encryptStrategyFactory.getStrategyWithType(encryptProperties.getAlgorithm());
                // 获取注解上声明的加解密类
                Class clazz = decrypt.value();
                // 获取注解上声明的加密参数名
                String encryptStrName = decrypt.encryptStrName();

                for (int i = 0; i < args.length; i++) {
                    // 如果是clazz类型则说明使用了加密字符串encryptStr传递的加密参数
                    if(clazz.isInstance(args[i])){
                        //将args[i]转换为clazz表示的类对象
                        Object cast = clazz.cast(args[i]);
                        // 通过反射，执行getEncryptStr()方法，获取加密数据
                        Method method = clazz.getMethod(getMethodName(encryptStrName));
                        // 执行方法，获取加密数据
                        String encryptStr = (String) method.invoke(cast);
                        // 加密字符串是否为空
                        if(StrUtil.isNotBlank(encryptStr)){
                            // 解密
                            log.info("执行解密操作");
                            String decryptByPrivate = algorithmStrategy.decrypt(encryptStr);
                            log.info("解密后的参数:--->{}",decryptByPrivate);
                            // 转换vo
                            args[i] = JSON.parseObject(decryptByPrivate, (Type) args[i].getClass());
                        }else{
                            return R.error(ResultEnum.PARAM_HAVE_ENCRYPT);
                        }
                    }
                    // 其他类型，比如基本数据类型、包装类型就不使用加密解密了
                }
            }
            result = (R<?>) point.proceed(args);
        } catch (Throwable throwable) {
            if (throwable instanceof RRException) {
                throw new RRException(AlgorithmErrorEnum.DECRYPTION_ERROR);
            }
            log.error("error:{}", throwable.getMessage());
        }
        return result;
    }

    /**
     * 转化方法名，用于通过反射获取加密数据。
     *
     * @param name 方法名
     * @return 转化后的方法名
     */
    private String getMethodName(String name){
        String first = name.substring(0,1);
        String last = name.substring(1);
        first = StringUtils.upperCase(first);
        return "get" + first + last;
    }

    /**
     * 异常通知，用于处理解密过程中发生的异常。
     *
     * @param throwable 异常
     */
    @AfterThrowing(pointcut = "pointcut()", throwing = "throwable")
    public void doException(Throwable throwable) {
        log.error(String.valueOf(throwable));
    }
}
