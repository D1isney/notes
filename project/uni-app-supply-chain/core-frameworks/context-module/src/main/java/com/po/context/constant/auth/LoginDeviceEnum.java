package com.po.context.constant.auth;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 登录设备类型枚举类，用于定义不同的登录设备类型。
 *
 * <p>该枚举类提供了多种登录设备类型，包括网页、PC端、移动端、应用程序和小程序等。
 * 每种设备类型都有对应的编码，方便在系统中进行设备类型的识别和管理。</p>
 *
 * <p>此外，该枚举类还提供了一个静态的缓存映射，用于快速查找设备类型的枚举值。</p>
 *
 */
public enum LoginDeviceEnum {
    /**
     * 网页端登录设备类型。
     */
    WEB("web"),
    /**
     * PC端登录设备类型。
     */
    PC("pc"),
    /**
     * 移动端登录设备类型。
     */
    MOBILE("mobile"),
    /**
     * 应用程序端登录设备类型。
     */
    APP("app"),
    /**
     * 小程序端登录设备类型。
     */
    MINI_PROGRAM("miniProgram"),
    /**
     * 默认登录设备类型。
     */
    DEFAULT("default");

    /**
     * 登录设备的类型编码。
     */
    private final String type;

    /**
     * 枚举值的缓存映射。
     *
     * <p>用于存储类型编码到枚举值的映射，提高查找效率。</p>
     */
    private static final Map<String, LoginDeviceEnum> CACHE;

    /**
     * 静态初始化块，构建类型编码到枚举值的映射缓存。
     */
    static {
        // 构建类型编码到枚举值的映射缓存
        CACHE = Arrays.stream(LoginDeviceEnum.values()).collect(Collectors.toMap(LoginDeviceEnum::getType, Function.identity()));
    }

    /**
     * 根据类型编码获取对应的枚举值。
     *
     * @param type 类型编码。
     * @return 返回对应的枚举值，如果未找到则返回null。
     */
    public static LoginDeviceEnum get(String type) {
        return CACHE.get(type);
    }

    /**
     * 构造方法，初始化登录设备的类型编码。
     *
     * @param type 登录设备的类型编码。
     */
    LoginDeviceEnum(String type) {
        this.type = type;
    }

    /**
     * 获取登录设备的类型编码。
     *
     * @return 返回登录设备的类型编码。
     */
    public String getType() {
        return type;
    }
}