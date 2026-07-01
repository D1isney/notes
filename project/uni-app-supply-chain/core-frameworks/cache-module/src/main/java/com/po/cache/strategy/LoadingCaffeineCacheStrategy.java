package com.po.cache.strategy;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.CacheLoader;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.Expiry;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

public class LoadingCaffeineCacheStrategy<IN, OUT> extends AbstractCaffeineCacheStrategy<IN, OUT> {

    private final Function<List<IN>, Map<IN, OUT>> loadDataFunction;

    private Expiry<IN,? extends CaffeineCacheObject<OUT>> expiry;


    /**
     * 构建一个具有指定过期时间（以秒为单位）、指定的 loadData 函数和指定的 getKeyPrefix 函数的 Caffeine 缓存对象。
     * @param expireSeconds 过期时间（以秒为单位）。
     * @param loadDataFunction 用于加载数据的函数。
     */
    public LoadingCaffeineCacheStrategy(Long expireSeconds,TimeUnit timeUnit,
                                        Function<List<IN>, Map<IN, OUT>> loadDataFunction) {
        super(expireSeconds,timeUnit);
        this.loadDataFunction = loadDataFunction;
    }

    /**
     * 构建一个具有指定过期时间（以秒为单位）、指定的 loadData 函数和指定的 getKeyPrefix 函数的 Caffeine 缓存对象。
     * @param expireSeconds 过期时间（以秒为单位）。
     * @param loadDataFunction 用于加载数据的函数。
     */
    public LoadingCaffeineCacheStrategy(Long expireSeconds,TimeUnit timeUnit,
                                        Function<List<IN>, Map<IN, OUT>> loadDataFunction,Expiry<IN,? extends CaffeineCacheObject<OUT>> expiry) {
        super(expireSeconds,timeUnit);
        this.loadDataFunction = loadDataFunction;
        this.expiry = expiry;
    }

    @Override
    protected Cache<IN, CaffeineCacheObject<OUT>> cache(long expiredTime, TimeUnit timeUnit) {
        Caffeine<Object, Object> caffeine = Caffeine.newBuilder();
        if(Objects.nonNull(expiry)){
            caffeine.expireAfter(expiry);
        }else {
            caffeine.expireAfterWrite(expiredTime, TimeUnit.SECONDS);
        }
        /*return caffeine
                .build(new CacheLoader<>() {
                    @Override
                    public @Nullable CaffeineCacheObject<OUT> load(IN key) {return null;}
                    @Override
                    public Map<? extends IN, ? extends CaffeineCacheObject<OUT>> loadAll(Set<? extends IN> keys) throws Exception {
                        List<IN> originalKeyList = new ArrayList<>(keys);
                        Map<IN,CaffeineCacheObject<OUT>> r = new HashMap<>(originalKeyList.size());
                        Map<? extends IN, ? extends OUT> apply = loadDataFunction.apply(originalKeyList);
                        for (Map.Entry<? extends IN, ? extends OUT> entry : apply.entrySet()) {
                            r.put(entry.getKey(),new CaffeineCacheObject<>(entry.getValue(), expiredTime, timeUnit));
                        }
                        return r;
                    }
                });*/
        return caffeine.build();
    }
}