package com.po.auth.constant;

/**
 * JSON Web Token (JWT) 常量类。
 *
 * <p>此类定义了处理 JWT 时使用的各种常量，包括 JWT 令牌中不同部分的键、特殊值和缓存键前缀。</p>
 */
public interface JWTConstant {

    /**
     * 账号ID键。
     *
     * <p>用于在JWT中标识账号ID的键。</p>
     */
    String LOGIN_ID = "loginId";

    /**
     * 登录设备类型键。
     *
     * <p>用于在JWT中标识登录设备类型的键。</p>
     */
    String DEVICE = "device";

    /**
     * 有效截止期键。
     *
     * <p>用于在JWT中标识有效截止期的时间戳键。</p>
     */
    String EFF = "eff";

    /**
     * 随机字符串键。
     *
     * <p>用于在JWT中混入随机字符串的键，防止每次生成的token都是一样的。</p>
     */
    String RN_STR = "rnStr";

    /**
     * 永不过期的标记值。
     *
     * <p>当有效期被设为此值时，代表JWT令牌永不过期。</p>
     */
    long NEVER_EXPIRE = -1;

    /**
     * 值不存在的标记值。
     *
     * <p>表示一个值不存在的标记值。</p>
     */
    long NOT_VALUE_EXPIRE = -2;

    /**
     * 缓存键前缀。
     *
     * <p>用于在缓存中标识JWT相关数据的键前缀。</p>
     */
    String CACHE_KEY = "jwt:";

    /**
     * Token连接符。
     *
     * <p>用于连接Token前缀和Token值的字符。</p>
     */
    String TOKEN_CONNECTOR_CHAT = " ";

    /**
     * 设备缓存键前缀。
     *
     * <p>用于在缓存中标识设备信息的键前缀。</p>
     */
    String DEVICE_KEY = "device:";

}