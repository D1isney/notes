package com.po.dev.config.file;

import com.po.context.config.properties.file.FileProperties;
import com.po.file.controller.FileConvertController;
import com.po.file.controller.FileDataController;
import com.po.file.controller.FileOperationLogController;
import com.po.file.controller.FileStructureController;
import com.po.file.repository.FileDataRepository;
import com.po.file.repository.FileOperationLogRepository;
import com.po.file.repository.FileStructureRepository;
import com.po.file.service.*;
import com.po.file.service.impl.*;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnBean(FileEnableConfig.class)
@MapperScan("com.po.file.repository.*")
public class FileConfig {


    @Bean
    public FileDataRepository fileDataRepository(){
        return new FileDataRepository();
    }

    @Bean
    public FileOperationLogRepository fileOperationLogRepository(){
        return new FileOperationLogRepository();
    }

    @Bean
    public FileStructureRepository fileStructureRepository(){
        return new FileStructureRepository();
    }

    @Bean
    public FileConvertService fileConvertService(){
        return new FileServiceImpl();
    }

    @Bean
    public FileDataService fileDataService(){
        return new FileDataServiceImpl();
    }

    @Bean
    public FileDeleteService fileDeleteService(){
        return new FileDeleteServiceImpl();
    }

    @Bean
    public FileOperationLogService fileOperationLogService(){
        return new FileOperationLogServiceImpl();
    }

    @Bean
    public FileStructureService fileStructureService(){
        return new FileStructureServiceImpl();
    }

    @Bean
    public FileConvertController fileConvertController(){
        return new FileConvertController();
    }

    @Bean
    public FileDataController fileDataController(){
        return new FileDataController();
    }

    @Bean
    public FileOperationLogController fileOperationLogController(){
        return new FileOperationLogController();
    }

    @Bean
    public FileStructureController fileStructureController(){
        return new FileStructureController();
    }


    @Bean
    @ConfigurationProperties("com.po.file")
    @ConditionalOnMissingBean(FileProperties.class)
    public FileProperties fileProperties(){
        return new FileProperties();
    }

    @Bean
    @ConfigurationProperties("com.po.file.libre")
    @ConditionalOnMissingBean(FileProperties.LibreOfficeProperties.class)
    public FileProperties.LibreOfficeProperties libreOfficeProperties(){
        return new FileProperties.LibreOfficeProperties();
    }


}
