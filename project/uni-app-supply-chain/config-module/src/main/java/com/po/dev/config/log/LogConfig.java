package com.po.dev.config.log;

import com.po.log.controller.RequestLogController;
import com.po.log.repository.RequestLogRepository;
import com.po.log.service.RequestLogService;
import com.po.log.service.impl.RequestLogServiceImpl;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnBean(LogEnable.class)
public class LogConfig {

    @Bean
    public RequestLogRepository requestLogRepository() {
        return new RequestLogRepository();
    }

    @Bean
    public RequestLogService requestLogService() {
        return new RequestLogServiceImpl();
    }

    @Bean
    public RequestLogController requestLogController() {
        return new RequestLogController();
    }

}
