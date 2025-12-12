package com.example.adw.config;

import com.example.adw.header.RedisTokenInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AuthConfig implements WebMvcConfigurer {

    @Bean
    public RedisTokenInterceptor redisTokenInterceptor() {
        return new RedisTokenInterceptor();
    }


    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(redisTokenInterceptor())
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/auth/*");
    }
}
