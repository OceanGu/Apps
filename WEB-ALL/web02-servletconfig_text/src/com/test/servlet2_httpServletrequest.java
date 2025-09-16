package com.test;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Enumeration;

@WebServlet(value = "/asd")
public class servlet2_httpServletrequest extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        请求行 get/post url/uri http版本
        System.out.println(req.getMethod());
        System.out.println(req.getRequestURL());//完整的项目内的资源的路径 url是实现接口uri的类 http://localhost:8080/web02/asd
        System.out.println(req.getRequestURI());//项目内的资源的路径 uri是接口 /web02/asd
        System.out.println(req.getScheme());//协议
        System.out.println(req.getProtocol());//协议+版本号
        System.out.println(req.getLocalPort());//本应用容器的端口号
        System.out.println(req.getServerPort());//客户端发请求使用的端口号，
        // 使用代理服务器那么可能域本应用容器的端口号不同
        System.out.println(req.getRemotePort());//客户端软件的端口号
//        请求头
        System.out.println("-------------------");
        String accept1 = req.getHeader("Accept");
        System.out.println(accept1);
        System.out.println("-------------------");
        Enumeration<String> accept = req.getHeaderNames();
        while (accept.hasMoreElements()){
            String s = accept.nextElement();
            System.out.println(s+":"+req.getHeader(s));
        }

    }
}
