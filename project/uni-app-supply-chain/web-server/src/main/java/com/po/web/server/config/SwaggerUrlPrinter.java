package com.po.web.server.config;

import com.po.context.constant.CharacterConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.UnknownHostException;
/**
 * Swagger URL打印组件，用于在应用程序启动时打印Swagger文档的访问地址。
 * <p>
 * 该组件实现了Spring的ApplicationListener接口，监听ApplicationReadyEvent事件。
 * 当Spring Boot应用程序启动并准备好后，该组件将获取应用程序的上下文路径和端口号，
 * 并构造Swagger文档的访问地址，然后将其打印到日志中。
 * </p>
 * <p>
 * 获取本地主机的IP地址，并打印出另一个Swagger文档的访问地址，
 * 以便在非localhost的情况下也能访问Swagger UI。
 * </p>
 *
 * @see ApplicationListener
 * @see ApplicationReadyEvent
 * @see Logger
 * @see InetAddress
 */
@Component
public class SwaggerUrlPrinter implements ApplicationListener<ApplicationReadyEvent> {

    private static final Logger log = LoggerFactory.getLogger(SwaggerUrlPrinter.class);

    /**
     * 当应用程序准备就绪时，构造并打印Swagger文档的访问地址。
     *
     * @param event 应用程序准备就绪事件
     */
    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        String contextPath = event.getApplicationContext().getEnvironment().getProperty("server.servlet.context-path", CharacterConstants.EMPTY);
        String port = event.getApplicationContext().getEnvironment().getProperty("server.port", "8080");
        String rootPathInner = "http://localhost:" + port + contextPath;
        String rootPathOuter = rootPathInner;
        String addressUrl = rootPathInner + "/doc.html";

        try {
            String hostAddress = InetAddress.getLocalHost().getHostAddress();
            rootPathOuter = "http://" + hostAddress + ":" + port + contextPath;
        } catch (UnknownHostException ignored) {
        }
        String addressUrlOther = rootPathOuter + "/doc.html";

        log.info("项目访问地址: {}", rootPathInner);
        log.info("项目访问地址(外部访问): {}", rootPathOuter);
        log.info("项目接口文档地址: {}", addressUrl);
        log.info("项目接口文档地址(外部访问): {}", addressUrlOther);
    }

}