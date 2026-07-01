package com.po.cache.strategy;


import cn.hutool.core.collection.CollUtil;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Expiry;
import com.po.context.strategy.cache.CacheStrategy;
import org.checkerframework.checker.index.qual.NonNegative;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public abstract class AbstractCaffeineCacheStrategy<IN,OUT> implements CacheStrategy<IN, OUT> {


    private final Cache<IN, CaffeineCacheObject<OUT>> cache;

    private final long expiredTime;

    private final TimeUnit timeUnit;

    public AbstractCaffeineCacheStrategy(long expiredTime, TimeUnit timeUnit) {
        this.expiredTime = expiredTime;
        this.timeUnit = timeUnit;
        cache = cache(expiredTime, timeUnit);
    }

    protected abstract Cache<IN, CaffeineCacheObject<OUT>>  cache(long expiredTime , TimeUnit timeUnit);



    /**
     * 从缓存中删除指定的键及其对应的值。
     *
     * @param key 要删除的缓存项的键。
     */
    @Override
    public void delete(IN key) {
        cache.invalidate(key);
    }


    /**
     * 检查缓存中是否包含指定的键。
     *
     * @param key 要检查的缓存项的键。
     * @return 如果缓存包含该键，则返回true，否则返回false。
     */
    @Override
    public Boolean exist(IN key) {
        return Objects.nonNull(get(key));
    }


    /**
     * 将值设置到缓存中，与给定的键关联。
     *
     * @param key   缓存项的键。
     * @param value 要设置的值。
     */
    @Override
    public void set(IN key, OUT value) {
        set0(key,value, expiredTime, timeUnit);
    }

    @Override
    public void set(IN key, OUT value, long time, TimeUnit timeUnit) {
        set0(key, value, time, timeUnit);
    }

    @Override
    public void set(IN key, OUT value, long time) {
        set0(key, value, time, timeUnit);
    }

    private void set0(IN key, OUT value,long time, TimeUnit timeUnit){
        cache.put(key, new CaffeineCacheObject<>(value, time, timeUnit));
    }

    /**
     * 批量获取一组键对应的缓存项。
     *
     * @param keys 要获取的缓存项的键列表。
     * @return 包含所有请求的键及其对应值的映射，如果某个键不存在，则该键对应的值为null。
     */
    @Override
    public Map<IN, OUT> getBatch(List<IN> keys) {
        Map<IN, CaffeineCacheObject<OUT>> allPresent = cache.getAllPresent(keys);
        return CollUtil.isEmpty(allPresent) ? Collections.emptyMap() : allPresent.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().getData()));
    }

    /**
     * 批量获取一组键对应的缓存项，并指定返回值的类型。
     *
     * @param keys      要获取的缓存项的键列表。
     * @param className 类名
     * @return 包含所有请求的键及其对应值的映射，如果某个键不存在，则该键对应的值为null。
     */
    @Override
    public List<OUT> getBatch(List<IN> keys, Class<?> className) {
        Map<IN, OUT> map = getBatch(keys);
        return keys.stream().map(map::get).collect(java.util.stream.Collectors.toList());
    }


    /**
     * 根据给定的键从缓存中获取值。
     *
     * @param key 缓存项的键。
     * @return 缓存项的值，如果键不存在则返回null。
     */
    @Override
    public OUT get(IN key) {
        CaffeineCacheObject<OUT> cacheObject = cache.getIfPresent(key);
        return Objects.isNull(cacheObject) ? null : cacheObject.getData();
    }

    /**
     * 批量设置一组键值对到缓存中。
     *
     * @param map 包含要设置的键值对的映射。
     */
    @Override
    public void setBatch(Map<IN, OUT> map) {
        setBatch0(map, expiredTime, timeUnit);
    }

    @Override
    public void setBatch(Map<IN, OUT> map, Long timestamp) {
        setBatch0(map,timestamp,timeUnit);
    }


    @Override
    public void setBatch(Map<IN, OUT> map, Long timestamp, TimeUnit timeUnit) {
        setBatch0(map,timestamp,timeUnit);
    }



    private void setBatch0(Map<IN, OUT> map, Long timestamp, TimeUnit timeUnit){
        Map<IN,CaffeineCacheObject<OUT>> cacheMap = new HashMap<>(map.size());
        map.forEach((key, value) -> cacheMap.put(key,new CaffeineCacheObject<>(value,timestamp,timeUnit)));
        if(!cacheMap.isEmpty()) cache.putAll(cacheMap);
    }


    /**
     * 批量删除一组键及其对应的缓存项。
     *
     * @param keys 要删除的缓存项的键列表。
     */
    @Override
    public void deleteBatch(List<IN> keys) {
        cache.invalidateAll(keys);
    }

    /**
     * 清空整个缓存。
     */
    @Override
    public void clear() {
        cache.invalidateAll();
    }

    static class CommonExpiry<IN,OUT> implements Expiry<IN,CaffeineCacheObject<OUT>> {

        @Override
        public long expireAfterCreate(IN key, CaffeineCacheObject<OUT> co, long l) {
            return co.getUnit().toNanos(co.getExpire());
        }

        @Override
        public long expireAfterUpdate(IN key, CaffeineCacheObject<OUT> co, long l, @NonNegative long l1) {
            return co.getUnit().toNanos(co.getExpire());
        }

        @Override
        public long expireAfterRead(IN key, CaffeineCacheObject<OUT> co, long l, @NonNegative long l1) {
            return co.getUnit().toNanos(co.getExpire());
        }

    }

}
