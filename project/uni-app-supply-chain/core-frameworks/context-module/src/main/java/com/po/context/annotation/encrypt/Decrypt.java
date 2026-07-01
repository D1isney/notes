package com.po.context.annotation.encrypt;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * 解密注解，用于指定需要解密的类或方法。
 * <p>
 * 该注解应用于方法上，以指示在执行方法之前需要对某些数据进行解密操作。
 * 主要用于处理敏感信息的解密等。
 * </p>
 * <p>
 * 使用该注解时，需要指定一个参数类，该类包含需要解密的加密数据。
 * 通过{@link #encryptStrName()}指定传递加密数据的属性名。
 * </p>
 * <p>
 * 示例：
 * <pre>
 * @ Decrypt(value = EncryptedData.class, encryptStrName = "encryptedValue")
 * public void processEncryptedData(EncryptedData data) {
 *     // 方法逻辑
 * }
 * </pre>
 * </p>
 *
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Decrypt {

    /**
     * 参数类，用来传递加密数据。
     * <p>
     * 只有方法参数中有此类或此类的子类才会执行解密操作。
     * </p>
     *
     * @return 解密数据的参数类
     */
    Class<?> value();

    /**
     * 参数类中传递加密数据的属性名。
     * <p>
     * 如果未指定或指定为默认值，则默认使用"encryptStr"作为加密数据的属性名。
     * </p>
     *
     * @return 加密数据的属性名
     */
    String encryptStrName() default "encryptStr";
}
