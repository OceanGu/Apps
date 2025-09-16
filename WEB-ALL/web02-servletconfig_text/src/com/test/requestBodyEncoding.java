package com.test;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/req")
public class requestBodyEncoding extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

//        req.setCharacterEncoding("utf-8");
//        请求体中的解码格式，根据html中的编码格式设置，在获取参数之前设置编码格式




//        resp.getWriter().write("你好  hello");//??  hello
//        浏览器对响应体中的解码格式默认为为gbk

//        不好
//        resp.setCharacterEncoding("gbk");
//        //设置响应体中的编码格式，这样解决响应体的编码格式不通用
//        resp.getWriter().write("你好   hello");//你好  hello

        //普适
        resp.setCharacterEncoding("utf-8");
        //保证使用的是下面传递的编码格式
         resp.setContentType("text/html;charset=utf-8");
        //告诉浏览器响应体的编码格式
        resp.getWriter().write("你好   hello");//你好  hello

    }
}
