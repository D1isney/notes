package com.po.dev.config.cache;

import com.po.cache.limit.CaffeineRateLimiterStorage;
import com.po.cache.limit.RedisRateLimiterStorage;
import com.po.context.cache.limit.RateLimiterStorage;
import com.po.context.common.exception.RRException;
import com.po.context.config.properties.cache.CacheProperties;
import com.po.context.constant.cache.CacheErrorEnum;
import com.po.context.constant.cache.CacheStrategyEnum;
import jakarta.annotation.Resource;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Objects;
/**
 * 速率限制配置类。
 * <p>
 * 该类用于配置和提供速率限制存储的实现。
 * 根据配置文件中指定的缓存类型，提供不同的速率限制存储实现。
 * </p>
 * <p>
 * 支持的缓存类型包括：
 * <ul>
 *     <li>本地缓存：使用{@link CaffeineRateLimiterStorage}实现。</li>
 *     <li>Redis缓存：预留接口，待实现。</li>
 * </ul>
 * </p>
 * <p>
 * 如果配置了不支持的缓存类型，将抛出{@link RRException}异常。
 * </p>
 *
 * @see RateLimiterStorage
 * @see CaffeineRateLimiterStorage
 * @see RRException
 * @see CacheErrorEnum
 */
@Configuration
@ConditionalOnBean(CacheConfigEnable.class)
public class RateLimiterConfig {


    /**
     * 提供速率限制存储实现的Bean。
     * <p>
     * 根据配置文件中指定的缓存类型，返回相应的速率限制存储实现。
     * 如果缓存类型为本地缓存，则返回{@link CaffeineRateLimiterStorage}的实例。
     * 如果缓存类型为Redis缓存，则返回Redis速率限制存储实现的实例（待实现）。
     * 如果缓存类型不支持，则抛出{@link RRException}异常。
     * </p>
     *
     * @return 速率限制存储实现的实例
     */
    @Bean
    public RateLimiterStorage rateLimiterStorage(CacheProperties cacheProperties) {
        if (Objects.equals(CacheStrategyEnum.REDIS, cacheProperties.getCacheStrategy())) {
            // todo 注入Redis速率限制存储实现
            return new RedisRateLimiterStorage();
        } else if (Objects.equals(CacheStrategyEnum.CAFFEINE, cacheProperties.getCacheStrategy())) {
            return new CaffeineRateLimiterStorage();
        } else {
            throw new RRException(CacheErrorEnum.CACHE_NONSUPPORT_ERROR);
        }
    }
}