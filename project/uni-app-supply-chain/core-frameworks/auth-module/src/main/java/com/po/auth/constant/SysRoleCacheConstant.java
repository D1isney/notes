package com.po.auth.constant;

/**
 * 系统角色缓存常量类。
 *
 * <p>此类定义了系统角色缓存相关的常量，包括用户角色缓存的键前缀、缓存有效期和Security角色前缀。</p>
 */
public interface SysRoleCacheConstant {

    /**
     * 用户角色缓存键前缀。
     *
     * <p>用于在缓存中标识用户角色数据的键前缀。</p>
     */
    String USER_ROLE_CACHE_KEY = "user:role:";

    /**
     * 用户角色缓存有效期。
     *
     * <p>用户角色数据在缓存中的有效期，单位为秒。在此时间后，缓存数据将自动过期。</p>
     * <p>默认设置为7天。</p>
     */
    Long USER_ROLE_CACHE_EXPIRE = 60 * 60 * 24L * 7;

    /**
     * Security角色前缀。
     *
     * <p>在Spring Security中使用的角色前缀，用于在授权过程中标识角色。</p>
     */
//    String SECURITY_ROLE_PREFIX = "ROLE_";

}