package com.rhy.config;

import com.rhy.exceptionhandler.handler1;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.view.ContentNegotiatingViewResolver;


/**
 * *
 * 1.controLLer*
 * 2.全局异常处理器
 *
 * 3.handlerMapping handLerAdapter*
 * 4.静态资源处理
 * 3,6 @EnableWebMvc
 *
 * 5.jsp 视图解析器前后缀*
 * 6.json转化器
 * 7.拦截器...
 */
@Configuration
@ComponentScan({"com.rhy.controller","com.rhy.exceptionhandler"})
@EnableWebMvc
public class WebJavaConfig implements WebMvcConfigurer {
    @Override
    public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
        configurer.enable();//静态资源处理
    }

    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
        registry.jsp("/WEB-INF/",".jsp");//视图解析器前后缀
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new handler1()).addPathPatterns("/employee/*");
    }
}
