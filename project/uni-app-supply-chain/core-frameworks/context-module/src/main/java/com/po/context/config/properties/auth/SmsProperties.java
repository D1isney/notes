package com.po.context.config.properties.auth;

/**
 * 短信属性配置类，用于配置和存储短信相关属性。
 *
 * <p>该类通过@ConfigurationProperties注解与application.properties或application.yml文件中的短信配置进行绑定。</p>
 *
 */
public class SmsProperties {

    /**
     * 短信发送类型。
     */
    private String type;

    /**
     * 获取短信发送类型。
     *
     * @return 返回短信发送类型。
     */
    public String getType() {
        return type;
    }

    /**
     * 设置短信发送类型。
     *
     * @param type 短信发送类型。
     */
    public void setType(String type) {
        this.type = type;
    }
}