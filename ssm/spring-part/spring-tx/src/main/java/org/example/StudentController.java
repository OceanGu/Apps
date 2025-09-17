package org.example;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.jta.UserTransactionAdapter;

import java.util.List;

@Controller("studentController")
@Scope(scopeName = ConfigurableBeanFactory.SCOPE_SINGLETON)//单例
public class StudentController {
//    @Qualifier("studentService1")
    private StudentService studentService;

//    @Autowired
    public StudentController(StudentService studentService) {
        setStudentService(studentService);
    }

//    @Autowired
    @Resource
    public void setStudentService(StudentService studentService) {
        this.studentService = studentService;
    }

    public List<User> query(){
        return studentService.Query();
    }

}
