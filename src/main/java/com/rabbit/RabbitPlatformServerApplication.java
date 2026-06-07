package com.rabbit;

import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.embedded.tomcat.TomcatConnectorCustomizer;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.servlet.server.ConfigurableServletWebServerFactory;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import javax.annotation.PostConstruct;
import java.util.TimeZone;

@SpringBootApplication(scanBasePackages = {"cn.com.icbf","com.rabbit"}, exclude = {DruidDataSourceAutoConfigure.class})
@MapperScan("com.rabbit.dao")
@EnableDiscoveryClient
public class RabbitPlatformServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RabbitPlatformServerApplication.class, args);
    }

    //为了解决tomcat报错问题
    @Bean
    public ConfigurableServletWebServerFactory webServerFactory() {
        TomcatServletWebServerFactory factory = new TomcatServletWebServerFactory();
        factory.addConnectorCustomizers((TomcatConnectorCustomizer) connector -> connector.setProperty("relaxedQueryChars", "|{}[]"));
        return factory;
    }
//// 为了解决监控报错
//    @Bean({"threadPoolTaskExecutor", "webMvcAsyncTaskExecutor"})
//    public ThreadPoolTaskExecutor threadPoolTaskExecutor() {
//        return new ThreadPoolTaskExecutor();
//    }

    @PostConstruct
    void started() {
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+8"));
    }
}

