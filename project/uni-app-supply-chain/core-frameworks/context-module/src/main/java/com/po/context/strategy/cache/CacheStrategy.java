package com.po.context.strategy.cache;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 定义了一个缓存策略接口，用于提供基本的缓存操作。
 * <p>
 * 这个接口提供了获取、设置、删除缓存项，检查缓存项是否存在，批量获取、设置和删除缓存项，以及清空整个缓存的方法。
 * </p>
 *
 * @param <IN>  输入参数类型，用于定义键的类型
 * @param <OUT> 输出参数类型，定义了缓存值的类型。
 */
public interface CacheStrategy<IN, OUT> {

    /**
     * 根据给定的键从缓存中获取值。
     *
     * @param key 缓存项的键。
     * @return 缓存项的值，如果键不存在则返回null。
     */
    OUT get(IN key);

    /**
     * 将值设置到缓存中，与给定的键关联。
     *
     * @param key   缓存项的键。
     * @param value 要设置的值。
     */
    void set(IN key, OUT value);


    /**
     *
     * @param key 缓存项的键。
     * @param value 要设置的值。
     * @param time 时间。
     * @param timeUnit 单位
     */
    void set(IN key, OUT value, long time, TimeUnit timeUnit);

    /**
     *
     * @param key 缓存项的键。
     * @param value 要设置的值。
     * @param time 时间。默认单位为秒
     */
    void set(IN key, OUT value, long time);

    /**
     * 从缓存中删除指定的键及其对应的值。
     *
     * @param key 要删除的缓存项的键。
     */
    void delete(IN key);

    /**
     * 检查缓存中是否包含指定的键。
     *
     * @param key 要检查的缓存项的键。
     * @return 如果缓存包含该键，则返回true，否则返回false。
     */
    Boolean exist(IN key);

    /**
     * 批量获取一组键对应的缓存项。
     *
     * @param keys 要获取的缓存项的键列表。
     * @return 包含所有请求的键及其对应值的映射，如果某个键不存在，则该键对应的值为null。
     */
    Map<IN, OUT> getBatch(List<IN> keys);

    /**
     * 批量获取一组键对应的缓存项，并指定返回值的类型。
     * @param keys 要获取的缓存项的键列表。
     * @param className 类名
     * @return 包含所有请求的键及其对应值的映射，如果某个键不存在，则该键对应的值为null。
     */
    List<OUT> getBatch(List<IN> keys,Class<?> className);

    /**
     * 批量设置一组键值对到缓存中。
     *
     * @param map 包含要设置的键值对的映射。
     */
    void setBatch(Map<IN, OUT> map);

    /**
     * 批量设置一组键值对到缓存中，并指定过期时间。
     *
     * @param timestamp 缓存过期时间
     * @param map 包含要设置的键值对的映射。默认单位为秒
     */
    void setBatch(Map<IN, OUT> map,Long timestamp);


    /**
     * 批量设置一组键值对到缓存中，并指定过期时间。
     *
     * @param timestamp 缓存过期时间
     * @param map 包含要设置的键值对的映射。默认单位为秒
     * @param timeUnit 时间单位
     */
    void setBatch(Map<IN, OUT> map,Long timestamp,TimeUnit timeUnit);


    /**
     * 批量删除一组键及其对应的缓存项。
     *
     * @param keys 要删除的缓存项的键列表。
     */
    void deleteBatch(List<IN> keys);

    /**
     * 清空整个缓存。
     */
    void clear();
}