package com.rrhdyh.listener;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class applicationListener implements ServletContextListener, ServletContextAttributeListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext servletContext = sce.getServletContext();
        System.out.println("application应用域初始化了:"+servletContext.hashCode());
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContext servletContext = sce.getServletContext();
        System.out.println("application应用域销毁了:"+servletContext.hashCode());
    }

    @Override
    public void attributeAdded(ServletContextAttributeEvent scae) {
        ServletContext servletContext = scae.getServletContext();
        System.out.println("application应用域:"+servletContext.hashCode());
        System.out.println("增加了："+scae.getName()+":"+scae.getValue());
    }

    @Override
    public void attributeRemoved(ServletContextAttributeEvent scae) {
        ServletContext servletContext = scae.getServletContext();
        System.out.println("application应用域:"+servletContext.hashCode());
        System.out.println("删除了："+scae.getName()+":"+scae.getValue());
    }

    @Override
    public void attributeReplaced(ServletContextAttributeEvent scae) {
        ServletContext servletContext = scae.getServletContext();
        System.out.println("application应用域:"+servletContext.hashCode());
        //显示的修改之前的值
        System.out.println("更改了"+scae.getName()+"的值:"+scae.getValue());
        //这样能显示修改后的值
        System.out.println("更改了"+scae.getName()+"的值:"+servletContext.getAttribute(scae.getName()));
    }
}
