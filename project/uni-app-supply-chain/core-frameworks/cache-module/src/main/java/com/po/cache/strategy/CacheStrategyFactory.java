package com.po.cache.strategy;

import com.po.context.common.exception.RRException;
import com.po.context.constant.cache.CacheErrorEnum;
import com.po.context.constant.cache.CacheStrategyEnum;
import com.po.context.strategy.cache.CacheStrategy;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 * 缓存策略工厂类。
 * <p>
 * 该类用于创建和提供不同的缓存策略实现。
 * 根据指定的缓存类型，提供相应的缓存策略实例。
 * </p>
 * <p>
 * 支持的缓存类型包括：
 * <ul>
 *     <li>Redis缓存：预留接口，待实现。</li>
 *     <li>本地缓存：使用Caffeine实现的缓存策略。</li>
 * </ul>
 * </p>
 * <p>
 * 如果配置了不支持的缓存类型，将抛出{@link RRException}异常。
 * </p>
 *
 * @see CacheStrategy
 * @see CaffeineCacheStrategy
 * @see LoadingCaffeineCacheStrategy
 * @see CacheStrategyEnum
 * @see RRException
 * @see CacheErrorEnum
 */
public class CacheStrategyFactory {
    /**
     * 创建缓存策略实例。
     * <p>
     * 根据指定的缓存类型，返回相应的缓存策略实例。
     * 如果缓存类型为Redis缓存，则返回Redis缓存策略实例（待实现）。
     * 如果缓存类型为本地缓存，则根据是否提供了加载数据的函数和获取键前缀的函数，
     * 返回{@link LoadingCaffeineCacheStrategy}或{@link CaffeineCacheStrategy}的实例。
     * 如果缓存类型不支持，则抛出{@link RRException}异常。
     * </p>
     *
     * @param cacheType 缓存类型
     * @param expireSeconds 缓存过期时间（秒）
     * @param loadDataFunction 加载数据的函数
     * @param <IN> 输入对象的类型
     * @param <OUT> 缓存数据的类型
     * @return 缓存策略实例
     */
    public static <IN, OUT> CacheStrategy<IN, OUT> createCacheStrategy(CacheStrategyEnum cacheType,
                                                                       Long expireSeconds,
                                                                       Function<List<IN>, Map<IN,OUT>> loadDataFunction,TimeUnit timeUnit) {
        if (Objects.equals(CacheStrategyEnum.REDIS, cacheType)) {
            // todo 注入Redis缓存实现
            //return new RedisCacheStrategy<>();
            return null;
        } else if (Objects.equals(CacheStrategyEnum.CAFFEINE, cacheType)) {
            if (Objects.nonNull(loadDataFunction)) {
                return new LoadingCaffeineCacheStrategy<>(expireSeconds,timeUnit, loadDataFunction);
            } else {
                return new CaffeineCacheStrategy<>(expireSeconds, timeUnit);
            }
        } else {
            throw new RRException(CacheErrorEnum.CACHE_NONSUPPORT_ERROR);
        }
    }
}