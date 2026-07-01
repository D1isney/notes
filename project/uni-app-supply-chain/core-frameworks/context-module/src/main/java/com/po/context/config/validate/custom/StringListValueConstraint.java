package com.po.context.config.validate.custom;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 字符串列表值约束验证器，用于验证字符串值是否在指定的字符串列表中。
 * <p>
 * 该类实现了ConstraintValidator接口，用于验证带有{@link StringListValue}注解的字段。
 * 它使用一个HashSet来存储允许的字符串值，以提高验证效率。
 * </p>
 * <p>
 * 验证器的初始化方法{@link #initialize(StringListValue)}用于从注解中获取允许的字符串值列表，
 * 并将其添加到HashSet中。验证方法{@link #isValid(String, ConstraintValidatorContext)}用于检查
 * 给定的字符串值是否在允许的列表中。
 * </p>
 * <p>
 * 如果字符串值为空，则验证通过。
 * </p>
 *
 * @see StringListValue
 * @see ConstraintValidator
 */
public class StringListValueConstraint implements ConstraintValidator<StringListValue, String> {

    /**
     * 存储允许的字符串值的集合。
     */
    private final Set<String> set = new HashSet<>();

    /**
     * 初始化方法，用于从注解中获取允许的字符串值列表。
     *
     * @param constraintAnnotation 字符串列表值注解
     */
    @Override
    public void initialize(StringListValue constraintAnnotation) {
        String[] values = constraintAnnotation.values();
        set.addAll(Arrays.asList(values));
    }

    /**
     * 判断给定的字符串值是否在允许的列表中。
     *
     * @param value 需要验证的字符串值
     * @param context 约束验证上下文
     * @return 如果值在允许的列表中或值为空，则返回true；否则返回false
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return set.contains(value);
    }
}