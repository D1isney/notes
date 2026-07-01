package com.po.web.server.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置类，用于定义和注册Swagger的OpenAPI Bean。
 * <p>
 * 该类通过Spring的@Configuration注解定义了一个配置类，用于初始化和配置Swagger的相关设置。
 * 它创建了一个OpenAPI Bean，用于定义API的基本信息，如标题、版本和描述。
 * </p>
 * <p>
 * Swagger是一个广泛使用的工具，用于生成、描述、调用和可视化RESTful Web服务。
 * 通过该配置类，可以方便地集成Swagger到Spring Boot应用程序中，以提供API文档支持。
 * </p>
 *
 * @see OpenAPI
 * @see Info
 */
@Configuration
public class SwaggerConfig {
    /**
     * 创建并配置OpenAPI Bean。
     * <p>
     * 该方法定义了API的基本信息，包括标题、版本和描述。
     * 这些信息将被Swagger UI使用，以显示API文档的基本信息。
     * </p>
     *
     * @return 配置好的OpenAPI实例
     */
    @Bean
    public OpenAPI springShopOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("接口文档列表")
                        .version("1.0")
                        .description("接口文档列表"));
    }
}