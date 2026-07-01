package com.po.auth.cache;

import com.po.auth.constant.SysUserCacheConstant;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.repository.SysUserRepository;
import com.po.cache.load.AbstractAutoLoadCache;
import com.po.context.config.properties.cache.CacheProperties;
import com.po.context.constant.cache.CacheStrategyEnum;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 系统用户缓存类。
 * 此类继承自抽象自动加载缓存类，用于存储和检索系统用户信息。
 * 它使用Spring框架的@Component注解，表明它是一个Spring管理的组件。
 * 该缓存类主要用于提高系统用户信息的检索效率，减少数据库或远程服务的调用。
 */
public class SysUserCache extends AbstractAutoLoadCache<String,Long, SysUser> {

    private final SysUserRepository sysUserRepository;



    public SysUserCache(CacheStrategyEnum cacheStrategyEnum, long expireTime, TimeUnit timeUnit, SysUserRepository sysUserRepository) {
        super(cacheStrategyEnum, expireTime,timeUnit);
        this.sysUserRepository = sysUserRepository;
    }



    @Override
    protected String getKeyPrefix() {
        return SysUserCacheConstant.LOGIN_USER_CACHE_KEY;
    }

    @Override
    protected Long unwrapKey(String key) {
        return Long.valueOf(key.substring(getKeyPrefix().length()));
    }

    /**
     * 根据输入对象获取缓存的键。
     *
     * @param req 输入对象
     * @return 缓存键
     */
    @Override
    protected String buildKey(Long req) {
        return getKeyPrefix() + req;
    }

    /**
     * 获取缓存的过期时间（秒）。
     *
     * @return 过期时间（秒）
     */
    @Override
    protected Long getExpireSeconds() {
        return SysUserCacheConstant.LOGIN_USER_CACHE_EXPIRE;
    }

    /**
     * 批量加载缓存数据。
     *
     * @param req 批量请求列表
     * @return 加载的缓存数据映射
     */
    @Override
    protected Map<String, SysUser> load(List<Long> req) {
        List<SysUser> userList = sysUserRepository.listByIds(req);
        return userList.stream().collect(Collectors.toMap((e)-> buildKey(e.getId()), Function.identity()));
    }




}
