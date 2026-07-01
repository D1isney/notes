package com.po.auth.cache;

import com.po.auth.constant.SysRoleCacheConstant;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.repository.SysRoleRepository;
import com.po.cache.load.AbstractLoadCache;
import com.po.context.constant.cache.CacheStrategyEnum;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 用户角色缓存类。
 * 此类继承自抽象非加载缓存类，用于存储和检索用户角色信息。
 * 它使用Spring框架的@Component注解，表明它是一个Spring管理的组件。
 * 该缓存类主要用于提高用户角色信息的检索效率，减少数据库或远程服务的调用。
 */

public class SysUserRoleCache extends AbstractLoadCache<String,Long, List<SysRole>> {

    private final SysRoleRepository sysRoleRepository;

    public SysUserRoleCache(CacheStrategyEnum cacheStrategyEnum, long expireTime, TimeUnit timeUnit, SysRoleRepository sysRoleRepository) {
        super(cacheStrategyEnum, expireTime,timeUnit);
        this.sysRoleRepository = sysRoleRepository;
    }

    /**
     * 根据输入对象获取缓存的键。
     *
     * @param req 输入对象
     * @return 缓存键
     */
    @Override
    protected String buildKey(Long req) {
        return SysRoleCacheConstant.USER_ROLE_CACHE_KEY + req;
    }


    /**
     * 根据用户ID获取角色列表
     *
     * @param userId 用户ID
     * @return 角色列表
     */
    public List<SysRole> getRoleListByUserId(Long userId) {
        return getOrLoadData(userId, () -> sysRoleRepository.getRoleListByUserId(userId));
    }

}
