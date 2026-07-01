package com.po.context.common.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.po.context.common.enums.CommonEnum;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.i18n.I18nUtils;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Path;
import org.springframework.validation.beanvalidation.SpringValidatorAdapter;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 业务校验工具类，提供一系列的校验方法。
 * <p>
 * 该类提供了一系列静态方法，用于在业务逻辑中进行各种校验，如对象非空、条件判断、集合大小等。
 * 如果校验不通过，则抛出RRException异常。
 * </p>
 * <p>
 * 该类还提供了对象字段校验的方法，使用SpringValidatorAdapter进行校验。
 * </p>
 *
 * @see SpringValidatorAdapter
 * @see RRException
 * @see ResultEnum
 * @see CommonEnum
 */
public class AssertUtil {

    /**
     * SpringValidatorAdapter 实例。
     */



    /**
     * 判断对象为 null，如果为 null 则抛出异常。
     *
     * @param object  对象
     * @param message 消息
     * @throws RRException 如果条件不为真
     */
    public static void isNull(Object object, String message) {
        if (Objects.isNull(object)) {
            throwException(null, message);
        }
    }
    public static void isNull(Object object, CommonEnum commonEnum) {
        if (Objects.isNull(object)) {
            throwException(commonEnum,null);
        }
    }

    /**
     * 判断对象不为 null，如果不为 null 则抛出异常。
     *
     * @param object  对象
     * @param message 消息
     * @throws RRException 如果条件不为真
     */
    public static void isNotNull(Object object, String message) {
        if (Objects.nonNull(object)) {
            throwException(null, message);
        }
    }
    public static void isNotNull(Object object, CommonEnum commonEnum) {
        if (Objects.nonNull(object)) {
            throwException(commonEnum,null);
        }
    }


    /**
     * 判断条件是否为真，如果为真则抛出异常。
     *
     * @param expression 条件值
     * @param message    异常信息
     * @throws RRException 如果条件不为真
     */
    public static void isTrue(boolean expression, String message) {
        if (expression) {
            throwException(null, message);
        }
    }
    /**
     * 判断条件是否为真，如果为真则抛出异常。
     *
     * @param expression 条件值
     * @param commonEnum 异常枚举
     * @throws RRException 如果条件不为真
     */
    public static void isTrue(boolean expression, CommonEnum commonEnum) {
        if (expression) {
            throwException(commonEnum, "");
        }
    }

    /**
     * 判断条件是否为假，如果不为真则抛出异常。
     *
     * @param expression 条件值
     * @param message    异常信息
     * @throws RRException 如果条件不为假
     */
    public static void isFalse(boolean expression, String message) {
        if (!expression) {
            throwException(null, message);
        }
    }

    /**
     * 判断条件是否为假，如果不为真则抛出异常。
     *
     * @param expression 条件值
     * @param commonEnum 异常枚举
     * @throws RRException 如果条件不为假
     */
    public static void isFalse(boolean expression, CommonEnum commonEnum) {
        if (!expression) {
            throwException(commonEnum, "");
        }
    }

    /**
     * 比较两个对象是否相等，如果不相等则抛出异常。
     *
     * @param source  源对象
     * @param target  目标对象
     * @param message 异常信息
     * @throws RRException 如果对象不相等
     */
    public static void equal(Object source, Object target, String message) {
        if (!ObjectUtil.equal(source, target)) {
            throwException(null, message);
        }
    }
    public static void equal(Object source, Object target, CommonEnum commonEnum) {
        if (!ObjectUtil.equal(source, target)) {
            throwException(commonEnum, null);
        }
    }

    /**
     * 比较两个对象是否不相等，如果相等则抛出异常。
     *
     * @param source  源对象
     * @param target  目标对象
     * @param message 异常信息
     * @throws RRException 如果对象相等
     */
    public static void notEqual(Object source, Object target, String message) {
        if (ObjectUtil.equal(source, target)) {
            throwException(null, message);
        }
    }
    public static void notEqual(Object source, Object target, CommonEnum commonEnum) {
        if (ObjectUtil.equal(source, target)) {
            throwException(commonEnum, null);
        }
    }

    /**
     * 判断对象是否不为空，如果不为空则抛出异常。
     *
     * @param object 对象
     * @param msg    信息
     * @throws RRException 如果对象相等
     */
    public static void isNotEmpty(Object object, String msg) {
        if (ObjectUtil.isNotEmpty(object)) {
            throwException(null, msg);
        }
    }
    public static void isNotEmpty(Object object, CommonEnum commonEnum) {
        if (ObjectUtil.isNotEmpty(object)) {
            throwException(commonEnum, null);
        }
    }

    /**
     * 判断对象是否为空，如果为空则抛出异常。
     *
     * @param object 对象
     * @param msg    信息
     * @throws RRException 如果对象相等
     */
    public static void isEmpty(Object object, String msg) {
        if (ObjectUtil.isEmpty(object)) {
            throwException(null, msg);
        }
    }
    public static void isEmpty(Object object, CommonEnum commonEnum) {
        if (ObjectUtil.isEmpty(object)) {
            throwException(commonEnum, null);
        }
    }

    /**
     * 判断集合是否为空，如果为空则抛出异常。
     *
     * @param collection 集合
     * @param msg        信息
     * @throws RRException 如果对象相等
     */
    public static void isEmpty(Collection<?> collection, String msg) {
        if (CollUtil.isEmpty(collection)) {
            throwException(null, msg);
        }
    }
    public static void isEmpty(Collection<?> collection,CommonEnum commonEnum) {
        if (CollUtil.isEmpty(collection)) {
            throwException(commonEnum, null);
        }
    }

    /**
     * 判断集合是否为空，如果为空则抛出异常。
     *
     * @param collection 集合
     * @param msg        信息
     * @throws RRException 如果对象相等
     */
    public static void isNotEmpty(Collection<?> collection, String msg) {
        if (CollUtil.isNotEmpty(collection)) {
            throwException(null, msg);
        }
    }
    /**
     * 判断集合是否不为空，如果不为空则抛出异常。
     *
     * @param collection 集合
     * @param commonEnum 异常枚举
     * @throws RRException 如果集合不为空
     */
    public static void isNotEmpty(Collection<?> collection, CommonEnum commonEnum) {
        if (CollUtil.isNotEmpty(collection)) {
            throwException(commonEnum, null);
        }
    }


    /**
     * 判断集合条数少于指定值，如果少于则抛出异常。
     *
     * @param collection 集合
     * @param msg        信息
     * @throws RRException 如果对象相等
     */
    public static void checkCollectionSizeLessThan(Collection<?> collection, Integer size, String msg) {
        isEmpty(collection, msg);
        checkLessThan(collection.size(), size, msg);
    }
    /**
     * 判断集合是否不为空，如果不为空则抛出异常。
     *
     * @param collection 集合
     * @param commonEnum 异常枚举
     * @throws RRException 如果集合不为空
     */
    public static void checkCollectionSizeLessThan(Collection<?> collection, Integer size, CommonEnum commonEnum) {
        isEmpty(collection, commonEnum);
        checkLessThan(collection.size(), size, commonEnum);
    }

    /**
     * 判断集合条数少于指定值，如果少于则抛出异常。
     *
     * @param collection 集合
     * @param msg        信息
     * @throws RRException 如果对象相等
     */
    public static void checkCollectionSizeGreaterThan(Collection<?> collection, Integer size, String msg) {
        isEmpty(collection, msg);
        checkGreaterThan(collection.size(), size, msg);
    }
    /**
     * 判断集合条数少于指定值，如果少于则抛出异常。
     *
     * @param collection 集合
     * @param commonEnum 异常枚举
     * @throws RRException 如果集合不为空
     */
    public static void checkCollectionSizeGreaterThan(Collection<?> collection, Integer size, CommonEnum commonEnum) {
        isEmpty(collection, commonEnum);
        checkGreaterThan(collection.size(), size, commonEnum);
    }

    /**
     * 判断小于
     *
     * @param size   大小
     * @param minNum 最小数量
     * @param msg    信息
     * @throws RRException 如果对象相等
     */
    public static void checkLessThan(Integer size, Integer minNum, String msg) {
        if (size < minNum) {
            throwException(null, msg);
        }
    }

    /**
     * 判断小于。
     *
     * @param size   大小
     * @param minNum 最小数量
     * @param commonEnum 异常枚举
     * @throws RRException 如果不小于
     */
    public static void checkLessThan(Integer size, Integer minNum, CommonEnum commonEnum) {
        if (size < minNum) {
            throwException(commonEnum, null);
        }
    }
    /**
     * 判断小于。
     *
     * @param size   大小
     * @param minNum 最小数量
     * @param msg    信息
     * @throws RRException 如果不小于
     */
    public static void checkLessThan(Long size, Long minNum, String msg) {
        if (size < minNum) {
            throwException(null, msg);
        }
    }

    /**
     * 判断小于。
     *
     * @param size   大小
     * @param minNum 最小数量
     * @param commonEnum 异常枚举
     * @throws RRException 如果不小于
     */
    public static void checkLessThan(Long size, Long minNum, CommonEnum commonEnum) {
        if (size < minNum) {
            throwException(commonEnum, null);
        }
    }


    /**
     * 检查大于
     *
     * @param size   大小
     * @param maxNum 最大数量
     * @param msg    信息
     * @throws RRException 如果对象相等
     */
    public static void checkGreaterThan(Integer size, Integer maxNum, String msg) {
        if (size > maxNum) {
            throwException(null, msg);
        }
    }
    /**
     * 检查大于。
     *
     * @param size   大小
     * @param maxNum 最大数量
     * @param commonEnum 异常枚举
     * @throws RRException 如果不大于
     */
    public static void checkGreaterThan(Integer size, Integer maxNum, CommonEnum commonEnum) {
        if (size > maxNum) {
            throwException(commonEnum, null);
        }
    }

    /**
     * 检查大于。
     *
     * @param size   大小
     * @param maxNum 最大数量
     * @param msg    信息
     * @throws RRException 如果不大于
     */
    public static void checkGreaterThan(Long size, Long maxNum, String msg) {
        if (size > maxNum) {
            throwException(null, msg);
        }
    }

    /**
     * 检查大于。
     *
     * @param size   大小
     * @param maxNum 最大数量
     * @param commonEnum 异常枚举
     * @throws RRException 如果不大于
     */
    public static void checkGreaterThan(Long size, Long maxNum, CommonEnum commonEnum) {
        if (size > maxNum) {
            throwException(commonEnum, null);
        }
    }

    /**
     * 检查不以指定字符串开始。
     *
     * @param source  源字符串
     * @param target  目标字符串
     * @param msg     信息
     * @throws RRException 如果以指定字符串开始
     */
    public static void checkNotStartWith(String source, String target, String msg) {
        if (StrUtil.startWith(source, target)) {
            throwException(null, msg);
        }
    }

    /**
     * 检查不以指定字符串开始。
     *
     * @param source  源字符串
     * @param target  目标字符串
     * @param commonEnum 异常枚举
     * @throws RRException 如果以指定字符串开始
     */
    public static void checkNotStartWith(String source, String target, CommonEnum commonEnum) {
        if (StrUtil.startWith(source, target)) {
            throwException(commonEnum, null);
        }
    }


    /**
     * 校验对象的字段参数。
     *
     * @param object  待校验对象
     * @param isGroup 是否分组校验
     * @param groups  待校验的组
     * @throws RRException 如果校验不通过
     */
    public static void validateEntity(Object object, Boolean isGroup, Class<?>... groups) {
        SpringValidatorAdapter SPRING_VALIDATOR_ADAPTER = SpringContextProvider.getBean(SpringValidatorAdapter.class);
        Set<ConstraintViolation<Object>> validate;
        if (isGroup) {
            validate = SPRING_VALIDATOR_ADAPTER.validate(object, groups);
        } else {
            validate = SPRING_VALIDATOR_ADAPTER.validate(object);
        }
        Map<Path, String> errorMap = validate.stream().collect(Collectors.toMap(ConstraintViolation::getPropertyPath, ConstraintViolation::getMessage));
        if (CollUtil.isNotEmpty(errorMap)) {
            throwException(ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR, errorMap);
        }
    }

    /**
     * 抛出异常。
     *
     * @param commonEnum 异常枚举
     * @param message    消息
     * @throws RRException 如果校验不通过
     */
    private static void throwException(CommonEnum commonEnum, String message) {
        if (Objects.isNull(commonEnum)) {
            commonEnum = ResultEnum.REQUEST_ERROR;
        }
        if (StrUtil.isBlank(message)) {
            message = commonEnum.getMsg();
        }
        String i18nMessage = I18nUtils.getMessage(commonEnum);
        if(StrUtil.isNotBlank(i18nMessage)) {
            message = i18nMessage;
        }
        throw new RRException(commonEnum.getCode(), message);
    }

    /**
     * 抛出异常。
     *
     * @param commonEnum 异常枚举
     * @param data       异常详情数据
     * @throws RRException 如果校验不通过
     */
    private static void throwException(CommonEnum commonEnum, Object data) {
        if (Objects.isNull(commonEnum)) {
            commonEnum = ResultEnum.REQUEST_ERROR;
        }
        String message = commonEnum.getMsg();
        String i18nMessage = I18nUtils.getMessage(commonEnum);
        if(StrUtil.isNotBlank(i18nMessage)) {
            message = i18nMessage;
        }
        throw new RRException(commonEnum.getCode(), message,data);
    }
}
