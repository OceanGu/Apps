package com.rrhdyh.schedule.Filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionListener;

import java.io.IOException;

@WebFilter(urlPatterns = {"/schedule/*","/showSchedule.html"})
public class Filter1 implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("schedule:filter");
//        HttpServletRequest httpServletRequest= (HttpServletRequest) servletRequest;
//        HttpServletResponse httpServletResponse= (HttpServletResponse) servletResponse;
//        HttpSession session = httpServletRequest.getSession();
//        System.out.println("Filter1 session id:"+session.getId());
//        Object sysUser = session.getAttribute("sysUser");
//        System.out.println("!!!!"+sysUser);
//        if (sysUser!=null)
//            filterChain.doFilter(servletRequest,servletResponse);
//        else {
//            httpServletResponse.sendRedirect("/login.html");
//        }
        filterChain.doFilter(servletRequest,servletResponse);
    }
}
