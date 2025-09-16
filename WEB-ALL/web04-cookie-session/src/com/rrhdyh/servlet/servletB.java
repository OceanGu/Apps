package com.rrhdyh.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


import java.io.IOException;
import java.util.Arrays;

@WebServlet("/servletB")
public class servletB extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
////        获取cookie
//        Cookie[] cookies = req.getCookies();
////        没有cookie，返回的是null,
//        System.out.println(cookies[0]);

        HttpSession session = req.getSession();
        String username = (String) session.getAttribute("username");
        System.out.println(session.isNew());
        System.out.println(session.getId());


    }
}
