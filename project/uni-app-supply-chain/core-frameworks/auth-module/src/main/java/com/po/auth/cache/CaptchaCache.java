package com.po.auth.cache;

import com.po.cache.load.AbstractLoadCache;
import com.po.context.auth.constant.CaptchaConstant;
import com.po.context.constant.cache.CacheStrategyEnum;

import java.util.concurrent.TimeUnit;

/**
 * 验证码缓存类。
 * 此类继承自抽象非加载缓存类，用于存储和检索验证码信息。
 * 它使用Spring框架的@Component注解，表明它是一个Spring管理的组件。
 * 该缓存类主要用于提高验证码的检索效率，减少数据库或远程服务的调用。
 */
public class CaptchaCache extends AbstractLoadCache<String,String, String> {


    public CaptchaCache(CacheStrategyEnum cacheStrategyEnum, long expireTime, TimeUnit timeUnit) {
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
        return CaptchaConstant.CAPTCHA_TYPE_KEY + req;
    }



}
