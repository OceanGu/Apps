package com.test;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/servlet5a")
public class Servlet5A_RequestForwarding extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("servlet5a执行了");
        //·请求转发通过HttpServletRequest对象获取请求转发器实现·
        // 请求转发是服务器内部的行为,对客户端是屏蔽的
        //·客户端只发送了一次请求客户端地址栏不变
        //·服务端只产生了一对请求和响应对象,这一对请求和响应对象会继续传递给下一个资源
        //·因为全程只有一个HttpServletRequset对象,所以请求参数可以传递,请求域中的数据也可以传递。
        // 请求转发可以转发给其他Servlet动态资源,也可以转发给一些静态资源以实现页面跳转
        //。请求转发可以转发给WEB-INF下受保护的资源
        //·请求转发不能转发到本项目以外的外部资源

        String user = req.getParameter("user");
        System.out.println("user:"+user);
//        RequestDispatcher rq = req.getRequestDispatcher("servlet5b");//获取请求转发器
//        RequestDispatcher rq = req.getRequestDispatcher("a.html");//获取请求转发器
//        RequestDispatcher rq = req.getRequestDispatcher("WEB-INF/a.html");//获取请求转发器
        //请求转发不能转发到外部资源
        RequestDispatcher rq = req.getRequestDispatcher("https://t.bilibili.com");
//        HTTP状态 404 - 未找到
//        类型 状态报告
//        消息 请求的资源[/web02/https://t.bilibili.com]不可用
//        描述 源服务器未能找到目标资源的表示或者是不愿公开一个已经存在的资源表示。
        rq.forward(req,resp);

    }
}
