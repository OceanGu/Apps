import org.example.StudentController;
import org.example.User;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.testng.annotations.Test;

import java.util.List;

public class test1 {
    @Test
    public void query(){
        ClassPathXmlApplicationContext applicationContext=new ClassPathXmlApplicationContext();
        applicationContext.setConfigLocation("a.xml");
        applicationContext.refresh();
        StudentController controller = applicationContext.getBean("controller",StudentController.class);
        List<User> query = controller.query();
        query.forEach(i->{
            System.out.println(i);
        });
    }
}
