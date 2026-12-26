package com.example.companyadmin.global.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${app.server-url}")
    private String serverUrl;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // JSP, Thymeleaf 양쪽에서 /css/**, /js/**, /images/** 경로로 static 리소스 접근 허용
        registry.addResourceHandler("/css/**")
                .addResourceLocations("classpath:/static/css/");
        registry.addResourceHandler("/js/**")
                .addResourceLocations("classpath:/static/js/");
        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // REST API 호출 시 CORS 허용 (운영 환경에서는 allowedOrigins를 실제 도메인으로 제한)
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:8080")
                .allowedOrigins(serverUrl)
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}

