package org.rrhdyh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import jakarta.annotation.Resource;
import java.util.List;
@Controller
public class StudentController {
    private StudentService studentService;
    @Resource
    public void setStudentService(StudentService studentService) {
        this.studentService = studentService;
    }
    public List<User> query(){
        return studentService.Query();
    }
}
