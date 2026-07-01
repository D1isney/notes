package com.po.context.config.properties.auth;

import com.po.context.auth.constant.CaptchaTypeEnum;
import com.po.context.constant.auth.AuthConstant;
import com.po.context.constant.auth.AuthorityTypeEnum;
import com.po.context.constant.auth.UserConstant;

import java.util.ArrayList;
import java.util.List;


/**
 * 安全属性配置类，用于配置和存储安全相关属性。
 *
 * <p>该类通过@ConfigurationProperties注解与application.properties或application.yml文件中的安全配置进行绑定。</p>
 *
 */
public class SecurityProperties {

    /**
     * 密码编码器的密钥。
     */
    private String encoderKey;

    /**
     * 权限认证类型。
     */
    private AuthorityTypeEnum authorityType;

    /**
     * 无需认证的URL白名单集合。
     */
    private List<String> ignoreUrls;

    private boolean enabledVerifyCode;

    private CaptchaTypeEnum captchaType;

    /**
     * 账号最小长度
     */
    private int usernameLengthMin = UserConstant.USERNAME_LENGTH_MIN;
    /**
     * 账号最大长度
     */
    private int usernameLengthMax = UserConstant.USERNAME_LENGTH_MAX;

    /**
     * 密码最小长度
     */
    private int passwordLengthMin = UserConstant.PASSWORD_LENGTH_MIN;

    /**
     * 密码最大长度
     */
    private int passwordLengthMax = UserConstant.PASSWORD_LENGTH_MAX;

    /**
     * 默认密码
     */
    private String defaultPassword = UserConstant.DEFAULT_PASSWORD;

    private List<String> whiteUser = new ArrayList<>();
    //超级管理员账号
    private String superManager = AuthConstant.ADMIN_TAG;

    /**
     * 是否开启拦截,如果关闭拦截,将不会拦截任何的url
     */
    private boolean enableGlobalInterceptor = true;



    public AuthorityTypeEnum getAuthorityType() {
        return authorityType;
    }

    public void setAuthorityType(AuthorityTypeEnum authorityType) {
        this.authorityType = authorityType;
    }

    public String getEncoderKey() {
        return encoderKey;
    }

    public void setEncoderKey(String encoderKey) {
        this.encoderKey = encoderKey;
    }

    public List<String> getIgnoreUrls() {
        return ignoreUrls;
    }

    public void setIgnoreUrls(List<String> ignoreUrls) {
        this.ignoreUrls = ignoreUrls;
    }

    public boolean isEnabledVerifyCode() {
        return enabledVerifyCode;
    }

    public void setEnabledVerifyCode(boolean enabledVerifyCode) {
        this.enabledVerifyCode = enabledVerifyCode;
    }

    public List<String> getWhiteUser() {
        return whiteUser;
    }

    public void setWhiteUser(List<String> whiteUser) {
        this.whiteUser = whiteUser;
    }

    public CaptchaTypeEnum getCaptchaType() {
        return captchaType;
    }

    public void setCaptchaType(CaptchaTypeEnum captchaType) {
        this.captchaType = captchaType;
    }

    public int getUsernameLengthMin() {
        return usernameLengthMin;
    }

    public void setUsernameLengthMin(int usernameLengthMin) {
        this.usernameLengthMin = usernameLengthMin;
    }

    public int getUsernameLengthMax() {
        return usernameLengthMax;
    }

    public void setUsernameLengthMax(int usernameLengthMax) {
        this.usernameLengthMax = usernameLengthMax;
    }

    public int getPasswordLengthMin() {
        return passwordLengthMin;
    }

    public void setPasswordLengthMin(int passwordLengthMin) {
        this.passwordLengthMin = passwordLengthMin;
    }

    public int getPasswordLengthMax() {
        return passwordLengthMax;
    }

    public void setPasswordLengthMax(int passwordLengthMax) {
        this.passwordLengthMax = passwordLengthMax;
    }

    public String getDefaultPassword() {
        return defaultPassword;
    }

    public void setDefaultPassword(String defaultPassword) {
        this.defaultPassword = defaultPassword;
    }

    public String getSuperManager() {
        return superManager;
    }

    public void setSuperManager(String superManager) {
        this.superManager = superManager;
    }

    public boolean isEnableGlobalInterceptor() {
        return enableGlobalInterceptor;
    }

    public void setEnableGlobalInterceptor(boolean enableGlobalInterceptor) {
        this.enableGlobalInterceptor = enableGlobalInterceptor;
    }


}
