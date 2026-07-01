package com.po.context.common.listen;

import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.AssertUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * Token事件中心事件发布器，用于管理和分发Token相关的事件。
 *
 * <p>该类负责维护一个Token监听器列表，提供注册、移除、清空监听器的方法，以及事件发布的方法。</p>
 *
 * <p>事件发布包括：账号登录、账号注销、账号被踢下线、账号被顶下线、账号被封禁和账号被解封等事件。</p>
 *
 * <p>通过该事件发布器，可以实现对Token生命周期的监控和管理，以及对用户登录状态的跟踪。</p>
 *
 */
public class TokenEventCenter {

    /**
     * 已注册的Token监听器列表。
     */
    private static List<TokenListener> listenerList = new ArrayList<>();

    /**
     * 获取已注册的所有侦听器。
     *
     * @return 返回侦听器列表。
     */
    public static List<TokenListener> getListenerList() {
        return listenerList;
    }

    /**
     * 重置侦听器集合。
     *
     * @param listenerList 新的侦听器列表。
     */
    public static void setListenerList(List<TokenListener> listenerList) {
        // 检查传入的侦听器列表是否为空
        AssertUtil.isEmpty(listenerList, ResultEnum.LISTEN_LIST_NOT_NULL);
        TokenEventCenter.listenerList = listenerList;
    }

    /**
     * 注册一个侦听器。
     *
     * @param listener 要注册的侦听器。
     */
    public static void registerListener(TokenListener listener) {
        // 检查传入的侦听器是否为空
        AssertUtil.isNull(listener, ResultEnum.LISTENER_NOT_NULL);
        listenerList.add(listener);
    }

    /**
     * 注册一组侦听器。
     *
     * @param listenerList 要注册的侦听器列表。
     */
    public static void registerListenerList(List<TokenListener> listenerList) {
        // 检查传入的侦听器列表是否为空
        AssertUtil.isEmpty(listenerList, ResultEnum.LISTEN_LIST_NOT_NULL);
        for (TokenListener listener : listenerList) {
            // 检查列表中的每个侦听器是否为空
            AssertUtil.isNull(listener, ResultEnum.LISTENER_NOT_NULL);
        }
        TokenEventCenter.listenerList.addAll(listenerList);
    }

    /**
     * 移除一个侦听器。
     *
     * @param listener 要移除的侦听器。
     */
    public static void removeListener(TokenListener listener) {
        listenerList.remove(listener);
    }

    /**
     * 移除指定类型的所有侦听器。
     *
     * @param cls 侦听器的类型。
     */
    public static void removeListener(Class<? extends TokenListener> cls) {
        ArrayList<TokenListener> listenerListCopy = new ArrayList<>(listenerList);
        for (TokenListener listener : listenerListCopy) {
            if (cls.isAssignableFrom(listener.getClass())) {
                listenerList.remove(listener);
            }
        }
    }

    /**
     * 清空所有已注册的侦听器。
     */
    public static void clearListener() {
        listenerList.clear();
    }

    /**
     * 判断是否已经注册了指定侦听器。
     *
     * @param listener 要检查的侦听器。
     * @return 返回是否已经注册。
     */
    public static boolean hasListener(TokenListener listener) {
        return listenerList.contains(listener);
    }

    /**
     * 判断是否已经注册了指定类型的侦听器。
     *
     * @param cls 侦听器的类型。
     * @return 返回是否已经注册。
     */
    public static boolean hasListener(Class<? extends TokenListener> cls) {
        for (TokenListener listener : listenerList) {
            if (cls.isAssignableFrom(listener.getClass())) {
                return true;
            }
        }
        return false;
    }

    // --------- 事件发布

    /**
     * 事件发布：账号登录。
     *
     * @param loginId    账号id。
     * @param tokenValue 本次登录产生的token值。
     * @param userName   用户名
     */
    public static void doLogin(Long loginId, String tokenValue, String userName) {
        for (TokenListener listener : listenerList) {
            listener.doLogin(loginId, tokenValue, userName);
        }
    }

    /**
     * 事件发布：账号注销。
     *
     * @param loginId    账号id。
     * @param tokenValue token值。
     * @param userName   用户名
     */
    public static void doLogout(Long loginId,String tokenValue, String userName) {
        for (TokenListener listener : listenerList) {
            listener.doLogout(loginId, tokenValue,userName);
        }
    }

    /**
     * 事件发布：账号被踢下线。
     *
     * @param loginId    账号id。
     * @param tokenValue token值。
     * @param userName   用户名
     */
    public static void doKickOut(Long loginId, String tokenValue, String userName) {
        for (TokenListener listener : listenerList) {
            listener.doKickOut(loginId, tokenValue,userName);
        }
    }

    /**
     * 事件发布：账号被顶下线。
     *
     * @param loginId    账号id。
     * @param tokenValue token值。
     * @param userName   用户名
     */
    public static void doReplaced(Long loginId, String tokenValue, String userName) {
        for (TokenListener listener : listenerList) {
            listener.doReplaced(loginId, tokenValue,userName);
        }
    }

    /**
     * 事件发布：账号被封禁。
     *
     * @param loginId     账号id。
     * @param disableTime 封禁时长，单位：秒。
     * @param userName   用户名
     */
    public static void doDisable(Long loginId, long disableTime, String userName) {
        for (TokenListener listener : listenerList) {
            listener.doDisable(loginId, disableTime,userName);
        }
    }

    /**
     * 事件发布：账号被解封。
     *
     * @param loginId   账号id。
     * @param userName   用户名
     */
    public static void doUntieDisable(Long loginId, String userName) {
        for (TokenListener listener : listenerList) {
            listener.doUntieDisable(loginId,userName);
        }
    }
}
