package com.po.auth.cache;

import com.po.auth.constant.JWTConstant;
import com.po.cache.load.AbstractLoadCache;
import com.po.context.constant.cache.CacheStrategyEnum;

import java.util.concurrent.TimeUnit;

/**
 * 登录设备缓存类。
 * 此类继承自抽象非加载缓存类，用于存储和检索登录设备的相关信息。
 * 它使用Spring框架的@Component注解，表明它是一个Spring管理的组件，自动装配到Spring应用上下文中。
 * 该缓存类主要用于提高登录设备信息的检索效率，减少对数据库或远程服务的频繁调用。
 */
public class LoginDeviceCache extends AbstractLoadCache<String,String, String> {

    public LoginDeviceCache(CacheStrategyEnum cacheStrategyEnum, long expireTime, TimeUnit timeUnit) {
        super(cacheStrategyEnum, expireTime,timeUnit);
    }

    /**
     * 根据输入对象获取缓存的键。
     *
     * @param req 输入对象
     * @return 缓存键
     */
    @Override
    protected String buildKey(String req) {
        return JWTConstant.DEVICE_KEY + req;
    }


}
