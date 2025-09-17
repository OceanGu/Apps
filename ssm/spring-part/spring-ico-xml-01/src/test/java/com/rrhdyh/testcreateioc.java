package com.rrhdyh;

import org.example.UserDao;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * 创建ioc容器并读取组件
 */
public class test_create_ioc {
    @Test
    public void createIoc() {
        //创建容器选择合适的容器实现即可!
        /**
         *接口*
         BeanFactory
         ApplicationContext

         *实现类*
         可以直接通过构造函数实例化!
         CLassPathXmLApplicationContext读取类路径下的xmL配置方式 cLasses
         FiLeSystemXmLAppLicationContext 读取指定文件位置的xml配置方式
         AnnotationConfigAppLicationContext 读取配置类方式的ioc容器
         webApplicationContext web项目专属的配置的ioc容器
         */

        ApplicationContext context=new ClassPathXmlApplicationContext("spring-02.xml");

//        ClassPathXmlApplicationContext context1=new ClassPathXmlApplicationContext();
//        context1.setConfigLocation("spring-02.xml");
//        context1.refresh();

        UserDao ud = (UserDao) context.getBean("userDao");

//根据类型获取,但是要求,同类型(当前类,或者之类,或者接口的实现类)只能有一个对象交给IoC容器管理
        UserDao ud1 = context.getBean(UserDao.class);
        
        UserDao ud2 = context.getBean("userDao",UserDao.class);
        ud2.hh();
    }

    @Test
    public void getBean() {

    }
}
