package com.po.auth.event;

import com.po.auth.domain.entity.SysUser;
import jakarta.servlet.http.HttpServletRequest;

/**
 * 更新登录用户地址信息事件类。
 *
 * <p>该类用于封装用户登录地址信息更新事件的相关数据。</p>
 *
 */
public class UpdateLoginUserAddressInfoEvent {
    /**
     * 用户ID。
     */
    private SysUser sysUser;

    private HttpServletRequest request;

    /**
     * 默认构造方法。
     */
    public UpdateLoginUserAddressInfoEvent() {
    }

    /**
     * 构造方法，用于初始化用户ID和请求对象。
     * @param sysUser 用户ID
     * @param request 请求对象
     */
    public UpdateLoginUserAddressInfoEvent(SysUser sysUser, HttpServletRequest request) {
        this.sysUser = sysUser;
        this.request = request;
    }



    public HttpServletRequest getRequest() {
        return request;
    }

    public void setRequest(HttpServletRequest request) {
        this.request = request;
    }

    /**
     * 获取用户ID。
     *
     * @return 返回用户ID。
     */
    public SysUser getSysUser() {
        return sysUser;
    }

    /**
     * 设置用户ID。
     *
     * @param userId 用户ID。
     */
    public void setSysUser(SysUser userId) {
        this.sysUser = userId;
    }
}