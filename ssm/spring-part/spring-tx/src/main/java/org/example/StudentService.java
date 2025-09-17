package org.example;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
@Service(value = "studentService")
public class StudentService {
//    @Resource(name = "studentDao")
    private StudentDao studentDao;


    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Resource
    public void setStudentDao(StudentDao studentDao) {
        this.studentDao = studentDao;
    }
    public List<User> Query(){
        return studentDao.Query();
    }
}
