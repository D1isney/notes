package com.po.auth.utils;

import cn.hutool.core.util.StrUtil;
import com.po.auth.cache.SysUserCache;
import com.po.auth.cache.TokenCache;
import com.po.cache.disable.DisableFactory;
import com.po.auth.domain.entity.SysUser;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.common.utils.ServletUtil;
import com.po.context.common.utils.SpringContextProvider;

/**
 * 安全工具类，提供与安全相关的静态方法。
 *
 * <p>该类包含了一系列与用户认证、授权和令牌操作相关的方法，用于在应用中方便地进行安全相关的操作。</p>
 */
public class SecurityUtil {
    /**
     * JWT配置属性的Bean。
     */
    public static final JWTProperties JWT_PROPERTIES = SpringContextProvider.getBean(JWTProperties.class);
    /**
     * 令牌缓存的Bean。
     */
    public static final TokenCache TOKEN_CACHE = SpringContextProvider.getBean(TokenCache.class);
    /**
     * 禁用存储的Bean。
     */
    public static final DisableFactory DISABLE_FACTORY = SpringContextProvider.getBean(DisableFactory.class);
    /**
     * 系统用户缓存的Bean。
     */
    public static final SysUserCache SYS_USER_CACHE = SpringContextProvider.getBean(SysUserCache.class);

    /**
     * 获取当前会话的账号ID，并将其转换为String类型。
     *
     * @return 账号ID的字符串表示。
     */
    public static String getLoginIdAsString() {
        String token = ServletUtil.getToken();
        if (StrUtil.isBlank(token)) {
            return "-2";
        }
        return String.valueOf(JWTUtil.getLoginId(token));
    }

    /**
     * 获取当前会话的账号ID，并将其转换为Integer类型。
     *
     * @return 账号ID的整型表示。
     */
    public static Integer getLoginIdAsInt() {
        String token = ServletUtil.getToken();
        if (StrUtil.isBlank(token)) {
            return -2;
        }
        return Integer.valueOf(String.valueOf(JWTUtil.getLoginId(token)));
    }

    /**
     * 获取当前会话的账号ID，并将其转换为Long类型。
     *
     * @return 账号ID的长整型表示。
     */
    public static Long getLoginIdAsLong() {
        String token = ServletUtil.getToken();
        if (StrUtil.isBlank(token)) {
            return -2L;
        }
        return Long.valueOf(String.valueOf(JWTUtil.getLoginId(token)));
    }

    /**
     * 从当前令牌中获取额外信息。
     *
     * @param key 额外信息的键。
     * @return 额外信息的值。
     */
    public static Object getExtra(String key) {
        return JWTUtil.getPayloads(ServletUtil.getToken()).get(key);
    }

    /**
     * 获取当前用户的信息。
     *
     * @return 当前用户的信息。
     */
    public static SysUser getCurrentUser() {
        return SYS_USER_CACHE.get(getLoginIdAsLong());
    }

    /**
     * 根据秒数禁用账号。
     *
     * @param userId      要禁用的账号ID。
     * @param disableTime 禁用时间，单位为秒。
     */
  /*  public static void disableBySecond(Long userId, long disableTime) {
        String token = ServletUtil.getToken();
        TOKEN_CACHE.set(token, Long.parseLong(String.valueOf(TokenStatusEnum.DISABLE.getCode())));
        DISABLE_FACTORY.getStrategyWithType().setUserDisable(userId, disableTime, TimeUnit.SECONDS);
        SysUser currentUser = getCurrentUser();
        TokenEventCenter.doDisable(userId, disableTime, currentUser.getUsername());
    }*/

    /**
     * 根据分钟数禁用账号。
     *
     * @param userId      要禁用的账号ID。
     * @param disableTime 禁用时间，单位为分钟。
     */
   /* public static void disableByMinute(Long userId, long disableTime) {
        String token = ServletUtil.getToken();
        TOKEN_CACHE.set(token, Long.parseLong(String.valueOf(TokenStatusEnum.DISABLE.getCode())));
        DISABLE_FACTORY.getStrategyWithType().setUserDisable(userId, disableTime, TimeUnit.MINUTES);
        SysUser currentUser = getCurrentUser();
        TokenEventCenter.doDisable(userId, disableTime, currentUser.getUsername());
    }*/

    /**
     * 解除账号的禁用状态。
     *
     * @param userId 要解除禁用的账号ID。
     */
 /*   public static void untieDisable(Long userId) {
        TOKEN_CACHE.set(ServletUtil.getToken(), userId);
        DISABLE_FACTORY.getStrategyWithType().removeUserDisableCache(userId);
        SysUser currentUser = getCurrentUser();
        TokenEventCenter.doUntieDisable(userId, currentUser.getUsername());
    }
*/
    /**
     * 检查账号是否被禁用。
     *
     * @param userId 要检查的账号ID。
     * @return 账号是否被禁用。
     */
   /* public static boolean isDisable(Long userId) {
        Boolean disable = DISABLE_FACTORY.getStrategyWithType().userIdDisable(userId);
        Long status = TOKEN_CACHE.get(ServletUtil.getToken());
        long disableStatus = Long.parseLong(String.valueOf(TokenStatusEnum.DISABLE.getCode()));
        return Objects.equals(status, disableStatus) && disable;
    }*/

    /**
     * 踢出用户，使其登出系统。
     *
     * @param userId 要踢出的账号ID。
     */
   /* public static void kickOut(Long userId) {
        TOKEN_CACHE.set(ServletUtil.getToken(), Long.parseLong(String.valueOf(TokenStatusEnum.KICK_OUT.getCode())));
        SysUser currentUser = getCurrentUser();
        TokenEventCenter.doKickOut(userId, ServletUtil.getToken(), currentUser.getUsername());
    }*/
}