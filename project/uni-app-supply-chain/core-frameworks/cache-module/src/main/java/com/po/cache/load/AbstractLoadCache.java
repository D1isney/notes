package com.po.cache.load;

import com.po.cache.strategy.CacheStrategyFactory;
import com.po.context.cache.LoadCache;
import com.po.context.constant.cache.CacheStrategyEnum;
import com.po.context.strategy.cache.CacheStrategy;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public abstract class AbstractLoadCache<KEY,IN, OUT> implements LoadCache<KEY,IN, OUT> {

    //缓存策略
    private final CacheStrategy<KEY, OUT> cacheStrategy;

    /**
     *
     * @param cacheStrategyEnum 缓存策列
     * @param expireTime 过期时间
     * @param timeUnit 过期时间单位
     */
    public AbstractLoadCache(CacheStrategyEnum cacheStrategyEnum,long expireTime,TimeUnit timeUnit) {
        cacheStrategy = initCacheStrategy(cacheStrategyEnum,expireTime,timeUnit);
    }

    protected CacheStrategy<KEY, OUT> initCacheStrategy(CacheStrategyEnum cacheStrategyEnum,long expireTime,TimeUnit timeUnit) {
        return CacheStrategyFactory.createCacheStrategy(cacheStrategyEnum, expireTime, null,timeUnit);
    }

    protected CacheStrategy<KEY, OUT> getCacheStrategy() {
        return cacheStrategy;
    }


    /**
     * 根据输入对象获取缓存的键。
     *
     * @param req 输入对象
     * @return 缓存键
     */
    protected abstract KEY buildKey(IN req);


    /**
     * 获取单个缓存数据。
     *
     * @param key 输入对象
     * @return 缓存数据
     */
    @Override
    public OUT get(IN key) {
        return cacheStrategy.get(buildKey(key));
    }

    /**
     * 获取单个缓存数据，若不存在，则加载数据再返回。
     * @param key key
     * @param loadData 加载数据的方法
     * @return 缓存数据
     */
    @Override
    public OUT getOrLoadData(IN key, Supplier<OUT> loadData) {
        OUT out = cacheStrategy.get(buildKey(key));
        if (Objects.isNull(out)) {
            set(key, loadData.get());
            return cacheStrategy.get(buildKey(key));
        } else {
            return out;
        }
    }

    /**
     * 设置单个缓存数据。
     *
     * @param key   key
     * @param value value
     */
    @Override
    public void set(IN key, OUT value) {
        cacheStrategy.set(buildKey(key), value);
    }

    /**
     * 删除单个缓存数据。
     *
     * @param key 输入对象
     */
    @Override
    public void delete(IN key) {
        cacheStrategy.delete(buildKey(key));
    }

    /**
     * 判断是否存在
     *
     * @param key 输入对象
     */
    @Override
    public boolean exist(IN key) {
        return cacheStrategy.exist(buildKey(key));
    }

    /**
     * 批量获取缓存数据。
     *
     * @param keys 输入对象列表
     * @return 缓存数据列表
     */
    @Override
    public Map<KEY, OUT> getBatch(List<IN> keys) {
        return cacheStrategy.getBatch(keys.stream().map(this::buildKey).toList());
    }


    /**
     * 批量设置缓存数据。
     *
     * @param map 输入对象列表
     */
    @Override
    public void setBatch(Map<IN, OUT> map) {
        cacheStrategy.setBatch(map.entrySet().stream().collect(Collectors.toMap(e -> buildKey(e.getKey()), Map.Entry::getValue)));
    }

    /**
     * 批量删除缓存数据。
     *
     * @param keys 输入对象列表
     */
    @Override
    public void deleteBatch(List<IN> keys) {
        cacheStrategy.deleteBatch(keys.stream().map(this::buildKey).toList());
    }

    /**
     * 清空所有缓存
     */
    @Override
    public void clear() {
        cacheStrategy.clear();
    }

    @Override
    public void set(IN key, OUT value, long time) {
        cacheStrategy.set(buildKey(key),value,time);
    }

    @Override
    public void set(IN key, OUT value, long time, TimeUnit timeUnit) {
        cacheStrategy.set(buildKey(key),value,time,timeUnit);
    }

}
