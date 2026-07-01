package com.po.web.server.config;

import cn.hutool.core.util.StrUtil;
import com.po.context.config.properties.GlobalContextProperties;
import com.po.context.constant.CharacterConstants;
import com.po.dev.config.auth.AuthConfigEnable;
import com.po.dev.config.cache.CacheConfigEnable;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Arrays;
import java.util.Objects;

/**
 * Web MVC配置类，用于自定义Spring MVC的配置。
 * <p>
 * 该类实现了WebMvcConfigurer接口，用于添加静态资源处理器和跨域配置。
 * </p>
 * <p>
 * 通过{@link #addResourceHandlers(ResourceHandlerRegistry)}方法，配置了静态资源的加载路径，
 * 包括上传文件的加载路径和Swagger UI的加载路径。
 * </p>
 * <p>
 * 通过{@link #addCorsMappings(CorsRegistry)}方法，配置了全局的跨域请求处理，
 * 允许所有域名访问，并设置了跨域请求的有效时间。
 * </p>
 *
 * @see WebMvcConfigurer
 * @see ResourceHandlerRegistry
 * @see CorsRegistry
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Resource
    private GlobalContextProperties globalContextProperties;

    /**
     * 配置静态资源处理器。
     *
     * @param registry 资源处理器注册器
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String frontLocation = globalContextProperties.getFrontLocation();
        if(Objects.nonNull(frontLocation) && !StrUtil.isEmpty(frontLocation) && !StrUtil.isBlank(frontLocation)) {
           registry.addResourceHandler("/**").addResourceLocations("file:" + frontLocation);
       }
        // 配置knife4j 显示文档
        registry.addResourceHandler("doc.html")
                .addResourceLocations("classpath:/META-INF/resources/");
        // 配置swagger-ui显示文档
        registry.addResourceHandler("swagger-ui.html")
                .addResourceLocations("classpath:/META-INF/resources/");
        // 公共部分内容
        registry.addResourceHandler("/webjars/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/");
    }


    //配置跨域访问
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.addAllowedOriginPattern("*");//替换这个// 允许所有域访问
        configuration.setAllowPrivateNetwork(true);
        configuration.setMaxAge(36000L);
        configuration.setExposedHeaders(Arrays.asList("fileName", "lastModified", "content-type", "content-length","Authorization"));
        configuration.setAllowedMethods(Arrays.asList(CharacterConstants.GET,CharacterConstants.POST,CharacterConstants.DELETE,CharacterConstants.PUT,CharacterConstants.OPTIONS,CharacterConstants.PATCH)); // 允许的方法
        configuration.setAllowedHeaders(Arrays.asList(CharacterConstants.AUTHORIZATION, CharacterConstants.CACHE_CONTROL, CharacterConstants.CONTENT_TYPE)); // 允许的头部信息
        configuration.setAllowCredentials(true); // 允许携带凭证（如cookies）
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration); // 对所有路径应用此CORS配置
        return source;
    }

    @Bean
    public CorsFilter getCorsFilter(CorsConfigurationSource corsConfigurationSource) {
        return new CorsFilter(corsConfigurationSource);
    }


    /**
     * 跨域配置。
     *
     * @param registry 跨域注册器
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("*")
                .allowedHeaders("*")
                .maxAge(3600)
                .allowCredentials(true);
    }

    @Bean
    public AuthConfigEnable authConfigEnable(){
        return new AuthConfigEnable();
    }


    @Bean
    public CacheConfigEnable cacheConfigEnable(){
        return new CacheConfigEnable();
    }


}