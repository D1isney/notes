package com.po.context.config.validate.custom;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.HashSet;
import java.util.Set;


/**
 * 整型列表值约束验证器，用于验证整数值是否在指定的列表中。
 * <p>
 * 该类实现了ConstraintValidator接口，用于验证带有{@link IntListValue}注解的字段。
 * 它使用一个HashSet来存储允许的整数值，以提高验证效率。
 * </p>
 * <p>
 * 验证器的初始化方法{@link #initialize(IntListValue)}用于从注解中获取允许的整数值列表，
 * 并将其添加到HashSet中。验证方法{@link #isValid(Integer, ConstraintValidatorContext)}用于检查
 * 给定的整数值是否在允许的列表中。
 * </p>
 * <p>
 * 如果整数值为空，则验证通过。
 * </p>
 *
 * @see IntListValue
 * @see ConstraintValidator
 */
public class IntListValueConstraint implements ConstraintValidator<IntListValue, Integer> {

    /**
     * 存储允许的整数值的集合。
     */
    private final Set<Integer> set = new HashSet<>();

    /**
     * 初始化方法，用于从注解中获取允许的整数值列表。
     *
     * @param constraintAnnotation 整型列表值注解
     */
    @Override
    public void initialize(IntListValue constraintAnnotation) {
        int[] values = constraintAnnotation.values();
        for (int value : values) {
            set.add(value);
        }
    }

    /**
     * 判断给定的整数值是否在允许的列表中。
     *
     * @param value 需要验证的整数值
     * @param context 约束验证上下文
     * @return 如果值在允许的列表中或值为空，则返回true；否则返回false
     */
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return set.contains(value);
    }
}