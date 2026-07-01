package com.po.auth.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.auth.IdentifyMember;
import com.po.context.auth.Organization;
import com.po.context.domain.entity.BaseEntity;
import com.po.context.common.enums.YesOrNoEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * 用户认证相关 实体类
 */
@Schema(name = "用户认证相关实体类", description = "用户认证相关 实体类")
@TableName("sys_user")
public class SysUser extends BaseEntity implements Serializable, IdentifyMember, UserDetails {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户名
     */
    @Schema(name = "username", description = "用户名", type = "String")
    private String username;

    /**
     * 密码
     */
    @Schema(name = "password", description = "密码", type = "String")
    private String password;

    /**
     * 昵称
     */
    @Schema(name = "name", description = "昵称", type = "String")
    private String name;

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

    /**
     * 归属地
     */
    @Schema(name = "homeLocation", description = "归属地", type = "String")
    private String homeLocation;

    /**
     * 所在地点ip地址
     */
    @Schema(name = "locationIp", description = "所在地点ip地址", type = "String")
    private String locationIp;

    /**
     * 账户是否过期(0已过期 ,1 未过期)
     *
     * @see YesOrNoEnum
     */
    @Schema(name = "accountNonExpired", description = "帐户是否过期(0已过期 ,1 未过期)", type = "Boolean")
    private Boolean accountNonExpired;

    /**
     * 账户是否被锁定(0已锁定,1 未锁定)
     *
     * @see YesOrNoEnum
     */
    @Schema(name = "accountNonLocked", description = "帐户是否被锁定(1 未锁定，0已锁定)", type = "Boolean")
    private Boolean accountNonLocked;

    /**
     * 密码是否过期(0已过期,1 未过期)
     *
     * @see YesOrNoEnum
     */
    @Schema(name = "credentialsNonExpired", description = "密码是否过期(0已过期,1 未过期)", type = "Boolean")
    private Boolean credentialsNonExpired;

    /**
     * 账户是否可用(0不可用,1 可用)
     *
     * @see YesOrNoEnum
     */
    @Schema(name = "enabled", description = "帐户是否可用(0不可用,1 可用)", type = "Boolean")
    private Boolean enabled;

    @Schema(name = "white", description = "帐户是为白名单(false:黑名单那,true:白名单)", type = "Boolean")
    private Boolean white;

    @Schema(name = "sys_organization_id", description = "部门Id", type = "Long")
    private Long sysOrganizationId;

    @TableField(exist = false)
    private Organization organization;

    @TableField(exist = false)
    private Collection<? extends GrantedAuthority> authorities;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    public void setAuthorities(Collection<? extends GrantedAuthority> authorities) {
        this.authorities = authorities;
    }

    public String getPassword() {
        return password;
    }


    @Override
    public void setId(Serializable id) {
        this.setId((Long) id);
    }

    @Override
    public String username() {
        return this.username;
    }

    @Override
    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String password() {
        return this.password;
    }

    @Override
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public Serializable organizationId() {
        return sysOrganizationId;
    }

    @Override
    public Boolean isWhite() {
        return this.white;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String getUsername() {
        return username;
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

    public String getHomeLocation() {
        return homeLocation;
    }

    public void setHomeLocation(String homeLocation) {
        this.homeLocation = homeLocation;
    }

    public String getLocationIp() {
        return locationIp;
    }

    public void setLocationIp(String locationIp) {
        this.locationIp = locationIp;
    }


    public void setAccountNonExpired(Boolean accountNonExpired) {
        this.accountNonExpired = accountNonExpired;
    }


    public void setAccountNonLocked(Boolean accountNonLocked) {
        this.accountNonLocked = accountNonLocked;
    }


    public void setCredentialsNonExpired(Boolean credentialsNonExpired) {
        this.credentialsNonExpired = credentialsNonExpired;
    }



    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void setWhite(Boolean white) {
        this.white = white;
    }

    @Override
    public boolean isAccountNonExpired() {
        return accountNonExpired;
    }

    @Override
    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return credentialsNonExpired;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }


    @Override
    public Organization getOrganization() {
        return organization;
    }

    @Override
    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public Long getSysOrganizationId() {
        return sysOrganizationId;
    }

    public void setSysOrganizationId(Long sysOrganizationId) {
        this.sysOrganizationId = sysOrganizationId;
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
                ", isEnabled=isEnabled"+
                '}';
    }
}