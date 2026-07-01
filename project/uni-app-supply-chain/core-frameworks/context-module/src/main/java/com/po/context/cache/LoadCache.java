package com.po.context.cache;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;


/**
 * 缓存加载统一接口
 * @param <I> 缓存key   -->in
 * @param <O> 缓存value -->out
 * @param <K> 缓存key的I的包装
 */
public interface LoadCache<K,I,O> {

    /**
     * 获取单个缓存数据。
     *
     * @param key 输入对象
     * @return 缓存数据
     */
    O get(I key);


    O getOrLoadData(I key, Supplier<O> loadData);

    /**
     * 批量获取缓存数据。
     *
     * @param keys 批量请求列表
     * @return 缓存数据映射
     */
    Map<K, O> getBatch(List<I> keys);

    /**
     * 删除单个缓存数据。
     *
     * @param key 输入对象
     */
    void delete(I key);

    /**
     * 批量删除缓存数据。
     *
     * @param keys 批量请求列表
     */
    void deleteBatch(List<I> keys);

    /**
     * 设置缓存
     * @param key
     * @param value
     */
    void set(I key, O value);


    /**
     *
     * @param key
     * @param value
     * @param time 超时时间 单位默认为秒(s)
     */
    void set(I key, O value,long time);

    void setBatch(Map<I, O> map);

    /**
     *
      * @param key
     * @param value
     * @param time 时间
     * @param timeUnit 时间单位
     */
    void set(I key, O value, long time, TimeUnit timeUnit);

    /**
     * 查看缓存是否存在
     * @param key
     * @return
     */
    boolean exist(I key);

    /**
     * 清空所有缓存
     */
    void clear();
}
