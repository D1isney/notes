package com.po.context.config.properties.auth;

import java.util.List;


/**
 * JWT属性配置类，用于配置和存储JWT相关属性。
 *
 * <p>该类通过@ConfigurationProperties注解与application.properties或application.yml文件中的JWT配置进行绑定。</p>
 *
 */
public class JWTProperties {

    /**
     * JWT Token的前缀。
     */
    private String prefix;

    /**
     * JWT加密密钥。
     */
    private String jwtSecretKey;

    /**
     * JWT Token的有效期（单位：秒）。
     */
    private Long timeout = 60000L;

    /**
     * 是否开启并发登录控制。
     */
    private Boolean openConcurrent;

    /**
     * 生成验证请求头
     */
    private String header;

    /**
     *
     */
    private String language = "Language";


    /**
     * 无需认证的URL白名单集合。
     */
    private List<String> ignoreUrls;




    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public Boolean getOpenConcurrent() {
        return openConcurrent;
    }

    public void setOpenConcurrent(Boolean openConcurrent) {
        this.openConcurrent = openConcurrent;
    }

    public String getJwtSecretKey() {
        return jwtSecretKey;
    }

    public void setJwtSecretKey(String jwtSecretKey) {
        this.jwtSecretKey = jwtSecretKey;
    }

    public Long getTimeout() {
        return timeout;
    }

    public void setTimeout(Long timeout) {
        this.timeout = timeout;
    }

    public List<String> getIgnoreUrls() {
        return ignoreUrls;
    }

    public void setIgnoreUrls(List<String> ignoreUrls) {
        this.ignoreUrls = ignoreUrls;
    }

    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
