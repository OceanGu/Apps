package test;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * servlet开发流程
 * 1 创建javawEB项目,同时将tomcat添加为当前项目的依赖
 * 2重写service方法service(HttpServLetRequest req,HttpServLetResponse resp)
 * 3在service方法中,定义业务处理代码
 * 4在web.xmL中,配置Servlet对应的请求映射路径
 * */

//第一次发生请求才会初始化实例化
//1实例化   构造器
//2初始化    init
//3接收请求,处理请求服务 service
// 4销毁     destory

//处理username
//    @WebServlet(value = "/s1",loadOnStartup = )
public class demo1 extends HttpServlet {
//        定义成员变量，成员变量会在不同线程栈中共享，
//        不要在方法中修改，会出现线程安全

    public demo1(){
    }


    @Override
    public void init() {
        try {
            super.init();
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }


    //建议重写例如doget()dopost()方法处理请求，
    // 可以不重写service方法，
    // 因为没办法处理其他类型的请求

    //如果doGet和doPost方法中,我们定义的代码都一样,
    // 可以让一个方法直接调用另一个方法清

    //后续使用了SpringWVC框架后,我们则无需继承HttpServlet,
    // 处理请求的方法也无需是do***或者service


    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String info="yes";
        String username = req.getParameter("username");
        if ("zs".equals(username)){
            info="no";
        }
//        resp.setHeader("Content-Type","text/html");
//        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();
        writer.write(info);
        writer.close();
    }

//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        String info="yes";
//        String username = req.getParameter("username");
//        if ("zs".equals(username)){
//            info="no";
//        }
////        resp.setHeader("Content-Type","text/html");
////        resp.setContentType("text/html");
//        PrintWriter writer = resp.getWriter();
//        writer.write(info);
//        writer.close();
//    }

    @Override
    public void destroy() {
        super.destroy();
    }
}
