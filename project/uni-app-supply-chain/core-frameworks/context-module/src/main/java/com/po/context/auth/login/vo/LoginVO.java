package com.po.context.auth.login.vo;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 登录响应信息传输对象。
 * 用于封装用户登录成功后的相关信息，如用户ID、Token值、Token名称等。
 */
@Schema(description = "登录响应信息传输对象")
public class LoginVO {

    /**
     * 用户ID。
     * <p>
     * 用户的唯一标识。
     */
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * Token值。
     * <p>
     * 用于后续请求的身份验证。
     */
    @Schema(description = "Token值")
    private String tokenValue;

    /**
     * Token名称。
     * <p>
     * 通常用于指定HTTP头中的Token名称。
     */
    @Schema(description = "指定HTTP头中的Token名称", example = "token")
    private String tokenName;

    /**
     * 是否包含前缀。
     * <p>
     * 表示Token值是否需要添加前缀（如 "Bearer "）。
     */
    @Schema(description = "是否包含前缀", example = "false")
    private boolean hasPrefix;

    /**
     * 设备信息。
     * <p>
     * 记录用户登录时使用的设备信息。
     */
    @Schema(description = "设备信息")
    private String device;

    @Schema(description = "是否有人在线")
    private boolean online;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getTokenValue() {
        return tokenValue;
    }

    public void setTokenValue(String tokenValue) {
        this.tokenValue = tokenValue;
    }

    public String getTokenName() {
        return tokenName;
    }

    public void setTokenName(String tokenName) {
        this.tokenName = tokenName;
    }

    public boolean isHasPrefix() {
        return hasPrefix;
    }

    public void setHasPrefix(boolean hasPrefix) {
        this.hasPrefix = hasPrefix;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }
}
