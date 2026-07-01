package com.po.context.auth.constant;

import com.po.context.auth.valid.AccountGroup;
import com.po.context.auth.valid.PhoneGroup;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
/**
 * 登录方法类型枚举类，用于定义不同的登录方法及其对应的策略和分组。
 *
 * <p>该枚举类提供了两种登录方法：账号登录和手机登录。
 * 每种登录方法都有对应的类型编码、策略值和分组类，方便在系统中进行登录方法的识别和处理。</p>
 *
 * <p>此外，该枚举类还提供了一个静态的缓存映射，用于快速查找登录方法的枚举值。</p>
 *
 */
public enum LoginMethodEnum {
    /**
     * 账号登录方法。
     *
     * <p>使用账号和密码进行登录，对应的策略为accountStrategy，分组类为AccountGroup。</p>
     */
    ACCOUNT("account", "accountStrategy", AccountGroup.class),
    /**
     * 手机登录方法。
     *
     * <p>使用手机号和验证码进行登录，对应的策略为phoneStrategy，分组类为PhoneGroup。</p>
     */
    PHONE("phone", "phoneStrategy", PhoneGroup.class);

    /**
     * 登录方法的类型编码。
     */
    private final String type;
    /**
     * 登录方法的策略值。
     */
    private final String value;
    /**
     * 登录方法的分组类。
     */
    private final Class<?> grouptClass;

    /**
     * 枚举值的缓存映射。
     *
     * <p>用于存储类型编码到枚举值的映射，提高查找效率。</p>
     */
    private static final Map<String, LoginMethodEnum> CACHE;

    /**
     * 静态初始化块，构建类型编码到枚举值的映射缓存。
     */
    static {
        // 构建类型编码到枚举值的映射缓存
        CACHE = Arrays.stream(LoginMethodEnum.values()).collect(Collectors.toMap(LoginMethodEnum::getType, Function.identity()));
    }

    /**
     * 根据类型编码获取对应的枚举值。
     *
     * @param type 类型编码。
     * @return 返回对应的枚举值，如果未找到则返回null。
     */
    public static LoginMethodEnum get(String type) {
        return CACHE.get(type);
    }

    /**
     * 构造方法，初始化登录方法的类型编码、策略值和分组类。
     *
     * @param type 登录方法的类型编码。
     * @param value 登录方法的策略值。
     * @param grouptClass 登录方法的分组类。
     */
    LoginMethodEnum(String type, String value, Class<?> grouptClass) {
        this.type = type;
        this.value = value;
        this.grouptClass = grouptClass;
    }

    /**
     * 获取登录方法的类型编码。
     *
     * @return 返回登录方法的类型编码。
     */
    public String getType() {
        return type;
    }

    /**
     * 获取登录方法的策略值。
     *
     * @return 返回登录方法的策略值。
     */
    public String getValue() {
        return value;
    }

    /**
     * 获取登录方法的分组类。
     *
     * @return 返回登录方法的分组类。
     */
    public Class<?> getGrouptClass() {
        return grouptClass;
    }
}