package com.po.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

/**
 * 用户信息 视图类
 */
@Schema(name = "用户信息 视图类", description = "用户信息 视图类")
public class SysUserVO extends BaseEntity {

    /**
     * 用户名
     * 
     */
    @Schema(name = "username", description = "用户名", type = "String")
    private String username;

    /**
     * 密码
     * 
     */
    @Schema(name = "password", description = "密码", type = "String")
    private String password;

    /**
     * 手机号
     * 
     */
    @Schema(name = "phone", description = "手机号", type = "String")
    private String phone;

    /**
     * 账号是否在线(0离线 1在线)
     * @see 
     */
    @Schema(name = "onlineStatus", description = "账号是否在线(0离线 1在线)", type = "Integer")
    private Integer onlineStatus;

    /**
     * 最后一次登录时间
     * 
     */
    @Schema(name = "lastLoginTime", description = "最后一次登录时间", type = "Date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastLoginTime;

    /**
     * 归属地
     * 
     */
    @Schema(name = "homeLocation", description = "归属地", type = "String")
    private String homeLocation;

    /**
     * 所在地点ip地址
     * 
     */
    @Schema(name = "locationIp", description = "所在地点ip地址", type = "String")
    private String locationIp;

    /**
     * 账户是否过期(0已过期 1 未过期)
     * @see 
     */
    @Schema(name = "accountNonExpired", description = "账户是否过期(0已过期 1 未过期)", type = "Integer")
    private Integer accountNonExpired;

    /**
     * 账户是否被锁定(0已锁定 1 未锁定)
     * @see 
     */
    @Schema(name = "accountNonLocked", description = "账户是否被锁定(0已锁定 1 未锁定)", type = "Integer")
    private Integer accountNonLocked;

    /**
     * 密码是否过期(0已过期 1 未过期)
     * @see 
     */
    @Schema(name = "credentialsNonExpired", description = "密码是否过期(0已过期 1 未过期)", type = "Integer")
    private Integer credentialsNonExpired;

    /**
     * 账户是否可用(0 不可用  1 可用)
     * @see 
     */
    @Schema(name = "enabled", description = "账户是否可用(0 不可用  1 可用)", type = "Integer")
    private Integer enabled;

    /**
     * 是否为白名单用户(0:否,1:是)
     * @see 
     */
    @Schema(name = "white", description = "是否为白名单用户(0:否,1:是)", type = "Integer")
    private Integer white;

    /**
     * 创建人
     * 
     */
    @Schema(name = "createId", description = "创建人", type = "Long")
    private Long createId;

    /**
     * 更新人
     * 
     */
    @Schema(name = "updateId", description = "更新人", type = "Long")
    private Long updateId;

    /**
     * 姓名
     * 
     */
    @Schema(name = "name", description = "姓名", type = "String")
    private String name;

    /**
     * 部门id
     * 
     */
    @Schema(name = "sysOrganizationId", description = "部门id", type = "Long")
    private Long sysOrganizationId;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public void setOnlineStatus(Integer onlineStatus){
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

    public Integer getAccountNonExpired() {
        return accountNonExpired;
    }

    public void setAccountNonExpired(Integer accountNonExpired){
        this.accountNonExpired = accountNonExpired;
    }

    public Integer getAccountNonLocked() {
        return accountNonLocked;
    }

    public void setAccountNonLocked(Integer accountNonLocked){
        this.accountNonLocked = accountNonLocked;
    }

    public Integer getCredentialsNonExpired() {
        return credentialsNonExpired;
    }

    public void setCredentialsNonExpired(Integer credentialsNonExpired){
        this.credentialsNonExpired = credentialsNonExpired;
    }

    public Integer getEnabled() {
        return enabled;
    }

    public void setEnabled(Integer enabled){
        this.enabled = enabled;
    }

    public Integer getWhite() {
        return white;
    }

    public void setWhite(Integer white){
        this.white = white;
    }

    public Long getCreateId() {
        return createId;
    }

    public void setCreateId(Long createId) {
        this.createId = createId;
    }

    public Long getUpdateId() {
        return updateId;
    }

    public void setUpdateId(Long updateId) {
        this.updateId = updateId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
                "username=username" +
                ", password=password" +
                ", phone=phone" +
                ", onlineStatus=onlineStatus" +
                ", lastLoginTime=lastLoginTime" +
                ", homeLocation=homeLocation" +
                ", locationIp=locationIp" +
                ", accountNonExpired=accountNonExpired" +
                ", accountNonLocked=accountNonLocked" +
                ", credentialsNonExpired=credentialsNonExpired" +
                ", enabled=enabled" +
                ", white=white" +
                ", createId=createId" +
                ", updateId=updateId" +
                ", name=name" +
                ", sysOrganizationId=sysOrganizationId" +
                '}';
    }
}