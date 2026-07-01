package com.po.web.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.context.annotation.FilterType;
import org.springframework.scheduling.annotation.EnableAsync;

//正常启动命令
//java -Dloader.path=libs/,BOOT-INF/classes/ -jar xx.jar --spring.config.additional-location=file:./app-conf/
//
//xjar启动命令

//[xjar.exe/xjar] java --add-opens java.base/jdk.internal.loader=ALL-UNNAMED --add-opens java.base/java.lang=ALL-UNNAMED --add-opens java.base/java.net=ALL-UNNAMED -Djava.library.path=xx -Dloader.path=libs/ -jar xx.jar

@EnableAsync
@ComponentScans(
        {
                @ComponentScan(value = "com.po.web.*",excludeFilters = {
                    @ComponentScan.Filter(type = FilterType.ASPECTJ, pattern = {"com.po.file.controller.*","com.po.log.controller.*"})
                }),
                @ComponentScan(value = "com.po.server.*"),
                @ComponentScan(value = "com.po.dev.*"),
                @ComponentScan(value = "com.po.auth.*"),
                @ComponentScan(value = "com.po.context.*")
        }
)
@SpringBootApplication
public class WebServerApplication {

    public static void main(String[] args) {
        try {
            SpringApplication.run(WebServerApplication.class, args);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

}