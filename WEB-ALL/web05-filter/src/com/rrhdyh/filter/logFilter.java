package com.rrhdyh.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.text.SimpleDateFormat;

/**
 *日志过滤器 记录请求的历史 将日志打印到控制台
 * 1实现Filter接口
 * 2重写过滤方法
 * 3配置过滤器,web.xmL,注解
*/
//@WebFilter(filterName = "logFilter",urlPatterns = "/servlet1")
public class logFilter implements Filter {
    SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yy-MM-dd;hh-mm-ss");
    /**
     * 过滤请求和响应 ，控制请求是否到达目标资源，响应是否到达客户端，
     * @param servletRequest
     * @param servletResponse
     * @param filterChain
     * @throws IOException
     * @throws ServletException
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
//        请求到达目标主之前进行处理和检查
        System.out.println("filter before servlet");
        HttpServletRequest httpRequest= (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse= (HttpServletResponse) servletResponse;
        String requestURI = httpRequest.getRequestURI();
        long t = System.currentTimeMillis();
        String format = simpleDateFormat.format(t);
        System.out.println(requestURI+":"+format+"开始被访问");

//        决定是否放行
        filterChain.doFilter(servletRequest,servletResponse);
//        resp生成响应报文之前对resp进行处理
        System.out.println("filter after servlet");
        long t1 = System.currentTimeMillis();
        String format1 = simpleDateFormat.format(t);
        System.out.println(requestURI+":"+format1+"结束被访问");
    }
}
