package com.po.domain.form;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * 用户信息 DTO类
 */
@Schema(description = "用户信息新增/编辑参数类")
public class SysUserFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 用户名
     * 
     */
    @NotBlank
    @Schema(name = "username", description = "用户名", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String username;

    /**
     * 密码
     * 
     */
    @NotBlank
    @Schema(name = "password", description = "密码", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String password;

    /**
     * 手机号
     * 
     */
    @NotBlank
    @Schema(name = "phone", description = "手机号", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String phone;

    /**
     * 账号是否在线(0离线 1在线)
     *  @see 
     */
    @NotNull
    @Schema(name = "onlineStatus", description = "账号是否在线(0离线 1在线)", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer onlineStatus;

    /**
     * 最后一次登录时间
     * 
     */
    @NotNull
    @Schema(name = "lastLoginTime", description = "最后一次登录时间", type = "Date",requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss",iso = DateTimeFormat.ISO.DATE_TIME)
    private Date lastLoginTime;

    /**
     * 归属地
     * 
     */
    @NotBlank
    @Schema(name = "homeLocation", description = "归属地", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String homeLocation;

    /**
     * 所在地点ip地址
     * 
     */
    @NotBlank
    @Schema(name = "locationIp", description = "所在地点ip地址", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String locationIp;

    /**
     * 账户是否过期(0已过期 1 未过期)
     *  @see 
     */
    @NotNull
    @Schema(name = "accountNonExpired", description = "账户是否过期(0已过期 1 未过期)", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer accountNonExpired;

    /**
     * 账户是否被锁定(0已锁定 1 未锁定)
     *  @see 
     */
    @NotNull
    @Schema(name = "accountNonLocked", description = "账户是否被锁定(0已锁定 1 未锁定)", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer accountNonLocked;

    /**
     * 密码是否过期(0已过期 1 未过期)
     *  @see 
     */
    @NotNull
    @Schema(name = "credentialsNonExpired", description = "密码是否过期(0已过期 1 未过期)", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer credentialsNonExpired;

    /**
     * 账户是否可用(0 不可用  1 可用)
     *  @see 
     */
    @NotNull
    @Schema(name = "enabled", description = "账户是否可用(0 不可用  1 可用)", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer enabled;

    /**
     * 是否为白名单用户(0:否,1:是)
     *  @see 
     */
    @NotNull
    @Schema(name = "white", description = "是否为白名单用户(0:否,1:是)", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer white;

    /**
     * 创建人
     * 
     */
    @NotNull
    @Schema(name = "createId", description = "创建人", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long createId;

    /**
     * 更新人
     * 
     */
    @NotNull
    @Schema(name = "updateId", description = "更新人", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long updateId;

    /**
     * 姓名
     * 
     */
    @NotBlank
    @Schema(name = "name", description = "姓名", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String name;

    /**
     * 部门id
     * 
     */
    @NotNull
    @Schema(name = "sysOrganizationId", description = "部门id", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long sysOrganizationId;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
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

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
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



}