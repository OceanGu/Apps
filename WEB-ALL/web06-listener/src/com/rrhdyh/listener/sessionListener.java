package com.rrhdyh.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.*;

import java.awt.desktop.UserSessionListener;
@WebListener
public class sessionListener implements HttpSessionListener, HttpSessionAttributeListener, HttpSessionActivationListener {
    @Override
    public void sessionWillPassivate(HttpSessionEvent se) {
//        钝化

    }

    @Override
    public void sessionDidActivate(HttpSessionEvent se) {
        HttpSessionActivationListener.super.sessionDidActivate(se);
    }

    @Override
    public void attributeAdded(HttpSessionBindingEvent se) {
        HttpSession session = se.getSession();
        System.out.println(session.hashCode()+"会话域：添加"+se.getName()+":"+se.getValue());
    }

    @Override
    public void attributeRemoved(HttpSessionBindingEvent se) {
        HttpSession session = se.getSession();
        System.out.println(session.hashCode()+"会话域：删除"+se.getName()+":"+se.getValue());
    }

    @Override
    public void attributeReplaced(HttpSessionBindingEvent se) {
        HttpSession session = se.getSession();
        System.out.println(session.hashCode()+"会话域：修改"+se.getName()+":"+se.getValue()+"为"+session.getAttribute(se.getName()));
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        System.out.println(session.hashCode()+"会话域创建了");
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        System.out.println(session.hashCode()+"会话域销毁了");
    }
}
