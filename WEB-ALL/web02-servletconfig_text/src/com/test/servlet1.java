package com.test;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Enumeration;

@WebServlet(
        urlPatterns = "/hhh",
        initParams = {@WebInitParam(name = "a",value = "ass"),@WebInitParam(name = "b",value = "bfff")}
)
public class servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.service(req, resp);
        ServletConfig servletConfig = this.getServletConfig();
        Enumeration<String> a = servletConfig.getInitParameterNames();
        while (a.hasMoreElements()){
            String s = a.nextElement();
            System.out.println(s+"="+servletConfig.getInitParameter(s));
        }
        ServletContext application = req.getServletContext();
        System.out.println(application.getAttribute("key1"));
    }
}

