package com.po.dev.config.business;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.po.server.business.repository.*")
public class BusinessConfig {

}
