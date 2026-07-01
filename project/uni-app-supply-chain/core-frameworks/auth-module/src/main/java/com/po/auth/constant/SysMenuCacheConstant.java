package com.po.auth.constant;

/**
 * 系统菜单缓存常量类。
 *
 * <p>此类定义了系统菜单缓存相关的常量，包括用户菜单缓存的键前缀和有效期。</p>
 */
public interface SysMenuCacheConstant {

    /**
     * 用户菜单缓存键前缀。
     *
     * <p>用于在缓存中标识用户菜单数据的键前缀。</p>
     */
    String USER_MENU_CACHE_KEY = "user:menu:";

    /**
     * 用户菜单缓存有效期。
     *
     * <p>用户菜单数据在缓存中的有效期，单位为秒。在此时间后，缓存数据将自动过期。</p>
     * <p>默认设置为7天。</p>
     */
    Long USER_MENU_CACHE_EXPIRE = 60 * 60 * 24L * 7;

}