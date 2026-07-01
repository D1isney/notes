package com.po.auth.constant;

/**
 * 系统用户缓存常量类。
 *
 * <p>此类定义了系统用户缓存相关的常量，包括登录用户缓存的键前缀和缓存有效期。</p>
 */
public interface SysUserCacheConstant {

    /**
     * 登录用户缓存键前缀。
     *
     * <p>用于在缓存中标识登录用户数据的键前缀。</p>
     */
    String LOGIN_USER_CACHE_KEY = "login:user:";

    /**
     * 登录用户缓存有效期。
     *
     * <p>登录用户数据在缓存中的有效期，单位为秒。在此时间后，缓存数据将自动过期。</p>
     * <p>默认设置为1天。</p>
     */
    Long LOGIN_USER_CACHE_EXPIRE = 60 * 60 * 24L;

}