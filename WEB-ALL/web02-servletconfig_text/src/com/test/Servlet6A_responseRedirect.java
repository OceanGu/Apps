package com.test;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/6a")
public class Servlet6A_responseRedirect extends HttpServlet {
//    ·响应重定向通过HttpServletResponse对象的sendRedirect方法实现

//    ·响应重定向是服务端通过302响应码和路径,告诉客户端自己去找其他资源,
//    是在服务端提示下的,客户端的行为·客户端至少发送了两次请求,客户端地址栏是要变化的

//    ·服务端产生了多对请求和响应对象,且请求和响应对象不会传递给下一个资源

//    。因为全程产生了多个HttpServletRequset对象.所以请求参数不可以传递,
//    请求域中的数据也不可以传递。重定向可以是其他Servlet动态资源,
//    也可以是—些静态资源以实现页面跳转，或者外部资源，百度，B站。。。

//    ·重定向不可以到给WEB-INF下受保护的资源

//    实现页面跳转，请求转发和响应重定向优先使用后者，在要传递参数或者访问web-inf下的资源的时候才使用请求转发
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        resp.setStatus(302);
////        resp.setHeader("location","https://t.bilibili.comhttps://t.bilibili.com");
//        resp.setHeader("location","6b");

//        resp.sendRedirect("6b");
//        resp.sendRedirect("https://t.bilibili.com");
        resp.sendRedirect("WEB-INF/a.html");//无法访问web-inf下的资源
    }
}
