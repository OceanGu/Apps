package com.rrhdyh.filterChain;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;
@WebFilter(filterName = "Filter3",urlPatterns = "/servlet1")
public class Filter3 implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("Filter3 before....");

        filterChain.doFilter(servletRequest,servletResponse);

        System.out.println("Filter3 after....");
    }
}

