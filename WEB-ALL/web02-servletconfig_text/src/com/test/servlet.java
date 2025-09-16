package com.test;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Enumeration;

public class servlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.service(req, resp);
        ServletConfig servletConfig = this.getServletConfig();
        Enumeration<String> a = servletConfig.getInitParameterNames();
        while (a.hasMoreElements()){
            String s = a.nextElement();
            System.out.println(s+"="+servletConfig.getInitParameter(s));
        }
        System.out.println("-------------------------");
//        ServletContext sc = this.getServletContext();
//        ServletContext sc = req.getServletContext();
        ServletContext sc = servletConfig.getServletContext();
        Enumeration<String> ipn = sc.getInitParameterNames();
        while (ipn.hasMoreElements()){
            String s = ipn.nextElement();
            System.out.println(s+"="+sc.getInitParameter(s));
        }
        System.out.println("-------------------------");
//        String path="";
//        FileOutputStream fo=new FileOutputStream(path+"/a.txt");
        //获取项目部署位置下的某个文件目录
        ServletContext sc1 = req.getServletContext();
        System.out.println(sc1.getRealPath("upload"));
        System.out.println("-------------------------");
        //获取项目部署位置的上下文路径（访问路径）
        System.out.println(req.getServletContext().getContextPath());
//SeveletContxt域对象使用
        System.out.println("-------------------------");
        sc.setAttribute("key1","value1");//设置或者修改域中数据
        sc.setAttribute("key1","value1111");//设置或者修改域中数据
        sc.setAttribute("key2","value2");//设置或者修改域中数据
        System.out.println(sc.getAttribute("key1"));
//        sc.removeAttribute("key1");
//        System.out.println(sc.getAttribute("key1"));


    }
}

