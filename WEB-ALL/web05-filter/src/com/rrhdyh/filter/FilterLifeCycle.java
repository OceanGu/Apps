package com.rrhdyh.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;
import java.text.SimpleDateFormat;

//@WebFilter(filterName = "FilterLifeCycle",urlPatterns = "/servlet1")
public class FilterLifeCycle implements Filter {
    public FilterLifeCycle() {
        System.out.println("构造");
    }
    /**
     * 构造，初始化，过滤，销毁
     */

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("初始化");
        String dateformat = filterConfig.getInitParameter("dateformat");
        System.out.println(new SimpleDateFormat(dateformat).format(System.currentTimeMillis()));
    }
//构造
//初始在 启动时候执行一次
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("过滤");
    }

    @Override
    public void destroy() {
//        服务关闭执行一次
        System.out.println("销毁");
    }



}
