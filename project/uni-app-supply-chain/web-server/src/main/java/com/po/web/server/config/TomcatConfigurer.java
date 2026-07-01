package com.po.web.server.config;

import org.apache.catalina.connector.Connector;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Tomcat配置类，用于自定义Tomcat服务器的配置。
 * <p>
 * 该类通过Spring的@Configuration注解定义了一个配置类，用于创建和配置TomcatServletWebServerFactory Bean。
 * 它通过添加连接器自定义器来修改Tomcat的路径和查询字符集，允许在URL路径和查询字符串中使用更多的字符。
 * </p>
 * <p>
 * 这种配置通常用于提高Web应用程序的URL路径的灵活性，允许使用更多的特殊字符。
 * </p>
 *
 * @see TomcatServletWebServerFactory
 * @see Connector
 */
@Configuration
public class TomcatConfigurer {

    /**
     * 创建和配置TomcatServletWebServerFactory Bean。
     *
     * @return 配置好的TomcatServletWebServerFactory实例
     */
    @Bean
    public TomcatServletWebServerFactory webServerFactory() {
        TomcatServletWebServerFactory factory = new TomcatServletWebServerFactory();
        factory.addConnectorCustomizers((Connector connector) -> {
            // 设置允许的路径字符
            connector.setProperty("relaxedPathChars", "\"<>[\\]^`{|}");
            // 设置允许的查询字符串字符
            connector.setProperty("relaxedQueryChars", "\"<>[\\]^`{|}");
        });
        return factory;
    }

}