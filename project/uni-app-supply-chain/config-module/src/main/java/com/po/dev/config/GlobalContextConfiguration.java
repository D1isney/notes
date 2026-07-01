package com.po.dev.config;

import com.po.context.config.properties.GlobalContextProperties;
import com.po.context.constant.CharacterConstants;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
public class GlobalContextConfiguration {


    @Bean
    @ConfigurationProperties("com.po.global.context")
    public GlobalContextProperties globalContextProperties() {
        return new GlobalContextProperties();
    }


    @Bean
    public MessageSource messageSource(){
        GlobalContextProperties globalContextProperties = globalContextProperties();
        ResourceBundleMessageSource source = new ResourceBundleMessageSource();
        source.setBasenames(globalContextProperties.getIn18nBasePath());
        source.setDefaultEncoding(CharacterConstants.ENCODING_UTF_8);
        return source;
    }


}
