package com.rrhdyh.headline.filters;

import com.rrhdyh.headline.common.Result;
import com.rrhdyh.headline.util.WebUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/*")
public class CrosFilter implements Filter {

    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws ServletException, IOException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        System.out.println(request.getMethod());
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        response.setHeader("Access-Control-Allow-Origin","*");
//        response.setHeader("Access-Control-Allow-Origin","http://localhost:5173");
        response.setHeader("Access-Control-Allow-Methods","POST,GET,PUT,OPTIONS,DELETE,HEAD" );
        response. setHeader ( "Access-Control-Max-Age","3600");
//        response. setHeader ( "Access-Control-Allow-Credentials","true");
        response.setHeader("Access-Control-Allow-Headers","access-control-allow-origin,authority, content-type,version-info,X-Requested-With" );

//         如果是跨域预检请求, 则直接在此响应200 业务码
        if (request.getMethod().equalsIgnoreCase("OPTIONS")) {
            WebUtil.writejson(Result.ok(null),response);
        } else {
            // 非预检请求, 放行即可
            filterChain.doFilter(servletRequest, servletResponse);
        }
    }
}
