package com.po.cache.load;

import com.po.cache.strategy.CacheStrategyFactory;
import com.po.context.constant.cache.CacheStrategyEnum;
import com.po.context.strategy.cache.CacheStrategy;

import java.lang.reflect.ParameterizedType;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 自动加载数据的抽象批量缓存实现。
 * <p>
 * 该类提供了一个抽象的缓存实现，用于自动加载和批量处理缓存数据。
 * 它使用泛型参数{@code IN}和{@code OUT}来表示输入和输出类型，使得它可以适用于不同的数据类型。
 * 缓存策略由{@link CacheStrategy}接口实现，可以通过配置文件指定不同的缓存实现。
 * </p>
 * <p>
 * 该类的主要功能包括：
 * <ul>
 *     <li>自动加载缓存数据：通过{@link #load(List)}方法批量加载缓存数据。</li>
 *     <li>批量获取缓存数据：通过{@link #getBatch(List)}方法批量获取缓存数据。</li>
 *     <li>删除缓存数据：通过{@link #deleteBatch(List)}方法批量删除缓存数据。</li>
 * </ul>
 * </p>
 * <p>
 * 子类需要实现以下抽象方法来完成具体的缓存逻辑：
 * <ul>
 *     <li>{@link #getKeyPrefix()}：获取缓存的键前缀。</li>
 *     <li>{@link #buildKey(IN)}：根据输入对象构建缓存键。</li>
 *     <li>{@link #getExpireSeconds()}：获取缓存的过期时间（秒）。</li>
 *     <li>{@link #load(List)}：批量加载缓存数据。</li>
 * </ul>
 * </p>
 * <p>
 * 该类使用{@link CacheStrategyFactory}来创建缓存策略实例。
 * </p>
 *
 * @param <IN> 输入对象的类型
 * @param <OUT> 缓存数据的类型
 * @see CacheStrategy
 * @see CacheStrategyFactory
 */
public abstract class AbstractAutoLoadCache<KEY,IN, OUT> extends AbstractLoadCache<KEY,IN, OUT> {
    /**
     * 缓存类型，通过配置文件指定。
     */
    private final CacheStrategyEnum cacheStrategyEnum;

    /**
     * 输出类型的类对象，用于泛型类型的操作。
     */
    private final Class<OUT> outClass;

    /**
     * 缓存策略实例，用于缓存数据的加载和删除。
     */

    public AbstractAutoLoadCache(CacheStrategyEnum cacheStrategyEnum,long expireTime,TimeUnit timeUnit) {
        super(cacheStrategyEnum,expireTime,timeUnit);
        this.cacheStrategyEnum = cacheStrategyEnum;
        ParameterizedType genericSuperclass = (ParameterizedType) this.getClass().getGenericSuperclass();
        this.outClass = (Class<OUT>) genericSuperclass.getActualTypeArguments()[1];;
    }



    @Override
    protected CacheStrategy<KEY, OUT> initCacheStrategy(CacheStrategyEnum cacheStrategyEnum, long timeout, TimeUnit timeUnit) {
        return CacheStrategyFactory.createCacheStrategy(cacheStrategyEnum, timeout, keys -> {
            List<IN> list = keys.stream().map(this::unwrapKey).toList();
            return load(list);
        },timeUnit);
    }

    /**
     * 获取缓存的键前缀。
     * <p>
     * 子类需要实现该方法来提供具体的键前缀。
     * </p>
     *
     * @return 缓存的键前缀
     */
    protected abstract String getKeyPrefix();

    protected abstract IN unwrapKey(KEY key);


    /**
     * 获取缓存的过期时间（秒）。
     * <p>
     * 子类需要实现该方法来提供具体的过期时间。
     * </p>
     *
     * @return 过期时间（秒）
     */
    protected abstract Long getExpireSeconds();

    /**
     * 批量加载缓存数据。
     * <p>
     * 子类需要实现该方法来提供具体的数据加载逻辑。
     * </p>
     *
     * @param req 批量请求列表
     * @return 加载的缓存数据映射
     */
    protected abstract Map<KEY, OUT> load(List<IN> req);



    /**
     * 获取单个缓存数据。
     * <p>
     * 该方法通过调用{@link #getBatch(List)}方法来实现。
     * </p>
     *
     * @param param 输入对象
     * @return 缓存数据
     */
    @Override
    public OUT get(IN param) {
        return getBatch(Collections.singletonList(param)).get(buildKey(param));
    }

    /**
     * 批量获取缓存数据。
     * <p>
     * 该方法首先去重请求列表，然后构建缓存键，接着从缓存中批量获取数据。
     * 如果有数据未命中缓存，则通过{@link #load(List)}方法重新加载数据，并更新缓存。
     * </p>
     *
     * @param params 批量请求列表
     * @return 缓存数据映射
     */
    @Override
    public Map<KEY, OUT> getBatch(List<IN> params) {
        if (params == null || params.isEmpty()) {
            return new HashMap<>(0);
        }
        // 去重
        params = params.stream().distinct().collect(Collectors.toList());
        // 组装key
        List<KEY> keys = params.stream().map(this::buildKey).collect(Collectors.toList());
        // 从缓存中批量获取获取
        List<OUT> valueList = getCacheStrategy().getBatch(keys, outClass);
        Map<KEY, OUT> load = reLoad(params, valueList);
        // 组装最后的结果
        Map<KEY, OUT> resultMap = new HashMap<>();
        for (int i = 0; i < params.size(); i++) {
            IN in = params.get(i);
            KEY key = buildKey(in);
            OUT out = Optional.ofNullable(valueList.get(i))
                    .orElse(load.get(key));
            resultMap.put(key, out);
        }
        return resultMap;
    }

    /**
     * 重新加载未命中缓存的数据。
     * <p>
     * 该方法找出未命中缓存的数据，然后通过{@link #load(List)}方法重新加载数据，并更新缓存。
     * </p>
     *
     * @param params 请求列表
     * @param valueList 从缓存中获取的数据列表
     * @return 重新加载的数据映射
     */
    private Map<KEY, OUT> reLoad(List<IN> params, List<OUT> valueList) {
        // 找出未命中的key
        List<IN> loadReqs = new ArrayList<>();
        for (int i = 0; i < valueList.size(); i++) {
            if (Objects.isNull(valueList.get(i))) {
                loadReqs.add(params.get(i));
            }
        }
        Map<KEY, OUT> load = new HashMap<>();
        // 不足的重新加载
        if (!loadReqs.isEmpty()) {
            load = load(loadReqs);
            // load
            Map<KEY, OUT> loadMap = load.entrySet().stream()
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
            getCacheStrategy().setBatch(loadMap, getExpireSeconds());
        }
        return load;
    }



}