package org.example;

import java.util.List;

public class StudentService {
    private StudentDao studentDao;

    public void setStudentDao(StudentDao studentDao) {
        this.studentDao = studentDao;
    }
    public List<User> Query(){
        return studentDao.Query();
    }
}
