package com.test;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/resp")
public class Servlet4_response extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        响应行
//        resp.setStatus(404);
//        响应头
        resp.setHeader("aa","bb");//自定义头
        resp.setContentType("text/html");
        resp.setHeader("Content-Type","text/html");
//        响应体内容设置
        PrintWriter writer = resp.getWriter();
        String s="<h1>hello,world</h1>";
        resp.setContentLength(s.getBytes().length);
        writer.print(s);
        //可以写入一个文件，这里不好使用,
        //想入字节流到响应体
//        ServletOutputStream outputStream = resp.getOutputStream();


    }
}
