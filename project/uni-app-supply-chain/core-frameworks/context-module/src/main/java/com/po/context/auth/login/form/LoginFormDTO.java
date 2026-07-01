package com.po.context.auth.login.form;

import com.po.context.auth.constant.LoginMethodEnum;
import com.po.context.auth.valid.AccountGroup;
import com.po.context.auth.valid.PhoneGroup;
import com.po.context.config.validate.custom.StringListValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

/**
 * 登录参数
 */
@Schema(name = "登录参数", description = "登录参数")
public class LoginFormDTO {



    /**
     * 登录方式。可以是账号登录或手机登录。
     * <p>
     * 可选值: "account" - 账号登录; "phone" - 手机登录
     *
     */
    @Schema(description = "登录方式", allowableValues = {"account", "phone"},type = "String", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(groups = {AccountGroup.class, PhoneGroup.class})
    @StringListValue(values = {"account", "phone"}, groups = {AccountGroup.class, PhoneGroup.class})
    private String loginMethod = LoginMethodEnum.ACCOUNT.getType();

    /**
     * 用户名。仅在使用账号登录时需要提供。
     */
    @Schema(description = "用户名，仅在使用账号登录时需要提供",type = "String", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(groups = {AccountGroup.class})
    private String username;

    /**
     * 密码。仅在使用账号登录时需要提供。
     */
    @Schema(description = "密码，仅在使用账号登录时需要提供",type = "String", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(groups = {AccountGroup.class})
    private String password;

    /**
     * 手机号码。仅在使用手机登录时需要提供。
     */
    @Schema(description = "手机号码，仅在使用手机登录时需要提供",type = "String", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @NotNull(groups = {PhoneGroup.class})
    private String phone;

    /**
     * 验证码。仅在使用手机登录时及开启验证码模式需要提供。
     */
    @Schema(description = "验证码。仅在使用手机登录时及开启验证码模式需要提供。",type = "String", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @NotNull(groups = {PhoneGroup.class})
    private String verifyCode;

    /**
     * 验证码密钥。仅在使用手机登录时及开启验证码模式需要提供。
     */
    @Schema(description = "验证码密钥。仅在使用手机登录时及开启验证码模式需要提供。",type = "String", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @NotNull(groups = {PhoneGroup.class})
    private String verifyCodeKey;

    @Schema(description = "是否强制登录",type = "boolean", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private boolean force;

    @Schema(description = "登录设备信息",type = "String", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String device;

    @Schema(description = "登录设备信息",type = "String", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private Map<String,Object> other;

    public String getLoginMethod() {
        return loginMethod;
    }

    public void setLoginMethod(String loginMethod) {
        this.loginMethod = loginMethod;
    }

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

    public String getVerifyCode() {
        return verifyCode;
    }

    public void setVerifyCode(String verifyCode) {
        this.verifyCode = verifyCode;
    }

    public String getVerifyCodeKey() {
        return verifyCodeKey;
    }

    public void setVerifyCodeKey(String verifyCodeKey) {
        this.verifyCodeKey = verifyCodeKey;
    }

    public boolean isForce() {
        return force;
    }

    public void setForce(boolean force) {
        this.force = force;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public Map<String, Object> getOther() {
        return other;
    }

    public void setOther(Map<String, Object> other) {
        this.other = other;
    }

    public static class LoginParamDTOBuilder {
        private String loginMethod;
        private String username;
        private String password;
        private String phone;
        private String verifyCode;
        private String verifyCodeKey;
        private LoginParamDTOBuilder() {
            super();
        }
        public static LoginParamDTOBuilder aLoginParamDTO() {
            return new LoginParamDTOBuilder();
        }
        public LoginParamDTOBuilder withLoginMethod(String loginMethod) {
            this.loginMethod = loginMethod;
            return this;
        }
        public LoginParamDTOBuilder withUsername(String username) {
            this.username = username;
            return this;
        }
        public LoginParamDTOBuilder withPassword(String password) {
            this.password = password;
            return this;
        }
        public LoginParamDTOBuilder withPhone(String phone) {
            this.phone = phone;
            return this;
        }
        public LoginParamDTOBuilder withVerifyCode(String verifyCode) {
            this.verifyCode = verifyCode;
            return this;
        }
        public LoginParamDTOBuilder withVerifyCodeKey(String verifyCodeKey) {
            this.verifyCodeKey = verifyCodeKey;
            return this;
        }


        public LoginFormDTO build() {
            LoginFormDTO dto = new LoginFormDTO();
            dto.setLoginMethod(loginMethod);
            dto.setUsername(username);
            dto.setPassword(password);
            dto.setPhone(phone);
            dto.setVerifyCode(verifyCode);
            dto.setVerifyCodeKey(verifyCodeKey);
            return dto;
        }
    }

}
