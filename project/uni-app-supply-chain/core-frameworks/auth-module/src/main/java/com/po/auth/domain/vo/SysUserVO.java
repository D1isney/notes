package com.po.auth.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.domain.entity.BaseEntity;
import com.po.context.common.enums.YesOrNoEnum;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

/**
 * 用户信息相关 视图类
 */
@Schema(name = "用户信息视图类", description = "用户信息视图类")
public class SysUserVO extends BaseEntity {

    /**
     * 用户名
     */
    @Schema(name = "userName", description = "用户名", type = "String")
    private String username;


    @Schema(name = "name", description = "昵称", type = "String")
    private String name;

    /**
     * 密码
     */
    @Schema(name = "password", description = "密码", type = "String")
    private String password;

    /**
     * 手机号
     */
    @Schema(name = "phone", description = "手机号", type = "String")
    private String phone;

    /**
     * 账号是否在线(0离线 1在线)
     *
     * @see YesOrNoEnum
     */
    @Schema(name = "onlineStatus", description = "账号是否在线(0离线 1在线)", type = "Integer")
    private Integer onlineStatus;

    /**
     * 最后一次登录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(name = "lastLoginTime", description = "最后一次登录时间", type = "Date")
    private Date lastLoginTime;


    public String getUsername() {
        return username;
    }

    public void setUsername(String userName) {
        this.username = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getOnlineStatus() {
        return onlineStatus;
    }

    public void setOnlineStatus(Integer onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    public Date getLastLoginTime() {
        return lastLoginTime;
    }

    public void setLastLoginTime(Date lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "SysUser{" +
                "userName=userName" +
                ", password=password" +
                ", phone=phone" +
                ", onlineStatus=onlineStatus" +
                ", lastLoginTime=lastLoginTime" +
                ", homeLocation=homeLocation" +
                ", locationIp=locationIp" +
                ", accountNonExpired=accountNonExpired" +
                ", accountNonLocked=accountNonLocked" +
                ", credentialsNonExpired=credentialsNonExpired" +
                ", isEnabled=isEnabled" +
                ", createId=createId" +
                ", updateId=updateId" +
                '}';
    }
}