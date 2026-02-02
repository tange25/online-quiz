package com.zhao.quiz.config;

import com.zhao.quiz.component.LoginHanderInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Autowired
    private LoginHanderInterceptor loginHanderInterceptor;

    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.setUseSuffixPatternMatch(false);
    }

    /**
     * 配置拦截器
     * @param registry
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //添加对用户是否登录的拦截器，并添加过滤项、排除项
        registry.addInterceptor(loginHanderInterceptor).addPathPatterns("/**")
                .excludePathPatterns("/index.html", "/", "/static", "/asserts/**", "/webjars/**")//排除样式、脚本、图片等资源文件
                .excludePathPatterns("/")
//                .excludePathPatterns("/index")
                .excludePathPatterns("/foreLogin")
                .excludePathPatterns("/backLogin")
                .excludePathPatterns("/backLogin/check")
                .excludePathPatterns("/foreCheck/check")
                .excludePathPatterns("/prexam/toAddStudent")
                .excludePathPatterns("/prexam/AddStudent");
//                .excludePathPatterns("/countdownPage");
    }
}
