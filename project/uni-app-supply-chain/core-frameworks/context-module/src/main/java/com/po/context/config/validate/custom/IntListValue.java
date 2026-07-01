package com.po.context.config.validate.custom;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * 整型列表值注解，用于验证注解字段的值是否在指定的整数值列表中。
 * <p>
 * 该注解可以应用于方法、字段、构造函数、参数和类型使用等位置，以确保其值满足特定的整数值列表。
 * 它使用{@link IntListValueConstraint}类来进行实际的验证操作。
 * </p>
 * <p>
 * 使用该注解时，可以通过{@link #message()}指定验证失败时的消息，通过{@link #groups()}指定验证组，
 * 通过{@link #payload()}指定负载，通过{@link #values()}指定允许的整数值列表。
 * </p>
 * <p>
 * 示例：
 * <pre>
 * public class Example {
 *     @ IntListValue(values = {1, 2, 3}, message = "值必须是1、2或3")
 *     private int value;
 * }
 * </pre>
 * </p>
 *
 * @see IntListValueConstraint
 * @see Constraint
 * @see Target
 * @see Retention
 */
@Documented
@Constraint(validatedBy = { IntListValueConstraint.class })
@Target({ ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE })
@Retention(RetentionPolicy.RUNTIME)
public @interface IntListValue {
    /**
     * 验证失败时的消息。
     * <p>
     * 默认值为"该字段只能指定类型数据"。
     * </p>
     *
     * @return 验证失败时的消息
     */
    String message() default "该字段只能指定类型数据";

    /**
     * 验证组。
     * <p>
     * 默认为空数组。
     * </p>
     *
     * @return 验证组数组
     */
    Class<?>[] groups() default {};

    /**
     * 负载。
     * <p>
     * 默认为空数组。
     * </p>
     *
     * @return 负载数组
     */
    Class<? extends Payload>[] payload() default {};

    /**
     * 允许的整数值列表。
     * <p>
     * 默认为空数组。
     * </p>
     *
     * @return 允许的整数值列表
     */
    int[] values() default {};
}