package com.rrhdyh.filterChain;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServlet;

import java.io.IOException;

//        Filter1 before....
//        Filter2 before....
//        Filter3 before....
//        servlet1
//        Filter3 after....
//        Filter2 after....
//        Filter1 after....
//使用web.xml,通过filter标签决定
@WebFilter(filterName = "Filter1",initParams = {@WebInitParam(name = "", value = "")},urlPatterns = {"/servlet1"},servletNames = {})
public class Filter1 implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("Filter1 before....");

        filterChain.doFilter(servletRequest,servletResponse);

        System.out.println("Filter1 after....");
    }
}
