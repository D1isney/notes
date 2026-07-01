package com.po.context.annotation.encrypt;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 加密注解，用于标识需要加密的类或方法。
 * <p>
 * 该注解可以应用于类或方法上，以指示在执行方法之前需要对某些数据进行加密操作。
 * 主要用于保护敏感信息，如密码、个人身份信息等。
 * </p>
 * <p>
 * 使用该注解时，通常会结合其他逻辑来实现数据的加密处理。
 * </p>
 * <p>
 * 示例：
 * <pre>
 * @ Encrypt
 * public class SensitiveDataService {
 *     public void processSensitiveData(SensitiveData data) {
 *         // 方法逻辑
 *     }
 * }
 * </pre>
 * </p>
 *
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Encrypt {

}