//Spring Boot 的 WebMvc 配置类，作用是给 `classpath:/static/` 下的静态资源开启**HTTP 强缓存**，
//让浏览器缓存静态文件，后续访问直接读本地缓存，减少请求、提升页面速度

package com.example.wrongbook.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// 给静态资源配置强缓存，浏览器下次直接本地拿，不问服务器
@Configuration
public class CacheConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/")
                .setCachePeriod(31536000); // 一年，单位为秒
    }
}
