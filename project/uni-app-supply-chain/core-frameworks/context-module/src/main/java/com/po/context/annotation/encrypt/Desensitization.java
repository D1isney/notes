package com.po.context.annotation.encrypt;

import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.po.context.common.enums.DesensitizationEnum;
import com.po.context.common.serialize.DesensitizationSerialize;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * 脱敏注解，用于指定需要脱敏的字段。
 * <p>
 * 该注解可以应用于类的字段上，以指示在序列化时需要对字段的值进行脱敏处理。
 * 主要用于保护敏感信息，如电话号码、身份证号、邮箱地址等。
 * </p>
 * <p>
 * 使用该注解时，可以通过{@link #type()}指定脱敏类型，通过{@link #start()}和{@link #end()}指定脱敏的起始和结束位置。
 * 如果未指定脱敏类型，则默认使用自定义脱敏方式。
 * </p>
 * <p>
 * 示例：
 * <pre>
 * public class User {
 *     @ Desensitization(type = DesensitizationEnum.MOBILE_PHONE)
 *     private String phoneNumber;
 *
 *     @ Desensitization(type = DesensitizationEnum.CUSTOM, start = 3, end = 7)
 *     private String idNumber;
 * }
 * </pre>
 * </p>
 *
 * @see DesensitizationEnum
 * @see DesensitizationSerialize
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@JacksonAnnotationsInside
@JsonSerialize(using = DesensitizationSerialize.class)
public @interface Desensitization {

    /**
     * 数据脱敏类型。
     * <p>
     * 指定脱敏的类型，如电话、邮箱、身份证等。
     * </p>
     *
     * @return 脱敏类型
     */
    DesensitizationEnum type() default DesensitizationEnum.CUSTOM;

    /**
     * 脱敏开始位置（包含）。
     * <p>
     * 指定脱敏的起始位置，从0开始计数。
     * 如果未指定或指定为0，则从字段值的开始位置进行脱敏。
     * </p>
     *
     * @return 脱敏开始位置
     */
    int start() default 0;

    /**
     * 脱敏结束位置（不包含）。
     * <p>
     * 指定脱敏的结束位置，不包含该位置的字符。
     * 如果未指定或指定为0，则根据脱敏类型自动确定结束位置。
     * </p>
     *
     * @return 脱敏结束位置
     */
    int end() default 0;
}