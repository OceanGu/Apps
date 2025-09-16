package com.rrhdyh.servlet;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/servletA")
public class servletA extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cookie cookie=new Cookie("keya","value");
        cookie.setPath("/servletB");
        cookie.setMaxAge(6000);//设置时效
        resp.addCookie(cookie);


////        session
//        String username = req.getParameter("username");
//        HttpSession session = req.getSession();
////        判断请求中有没有一个特殊的cookieJSESSIONID值***﹑***
//        // 1有
//            //根据JSESSIONID找对应session对象
//                //1找到了
//                //2没找到
//        //2没有
//            //创建一个新的session返回,并且向response对象中存放一个了JSESSIONID的cookie
//
////        session存在则使用旧的，否则创建
//        session.setAttribute("username",username);
//        System.out.println(session.isNew());
//        System.out.println(session.getId());
//        resp.setContentType("text/http;charset=utf-8");
//        resp.getWriter().write("成功");
//        session.setMaxInactiveInterval(6000);//60s
    }
}
