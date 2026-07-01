package com.po.auth.cache;

import com.po.auth.constant.SysMenuCacheConstant;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.repository.SysMenuRepository;
import com.po.cache.load.AbstractLoadCache;
import com.po.context.constant.cache.CacheStrategyEnum;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 系统用户菜单缓存类。
 * 此类用于存储和检索系统用户菜单信息的缓存。
 * 它使用Spring框架的@Component注解，表明它是一个Spring管理的组件。
 * 该缓存类主要用于提高系统用户菜单信息的检索效率，减少数据库或远程服务的调用。
 */

public class SysUserMenuCache extends AbstractLoadCache<String,Long, List<SysMenu>> {

    private final SysMenuRepository sysMenuRepository;

    public SysUserMenuCache(CacheStrategyEnum cacheStrategyEnum, long expireTime, TimeUnit timeUnit, SysMenuRepository sysMenuRepository) {
        super(cacheStrategyEnum, expireTime,timeUnit);
        this.sysMenuRepository = sysMenuRepository;
    }



    /**
     * 根据输入对象获取缓存的键。
     *
     * @param req 输入对象
     * @return 缓存键
     */
    @Override
    protected String buildKey(Long req) {
        return SysMenuCacheConstant.USER_MENU_CACHE_KEY + req;
    }


    /**
     * 根据用户ID获取角色列表
     *
     * @param userId 用户ID
     * @return 角色列表
     */
    public List<SysMenu> getMenuListByUserId(Long userId) {
        return getOrLoadData(userId, () -> sysMenuRepository.getMenuListByUserId(userId));
    }

}
