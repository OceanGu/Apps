package org.rrhdyh;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {
    private StudentDao studentDao;
    @Resource
    public void setStudentDao(StudentDao studentDao) {
        this.studentDao = studentDao;
    }
    public List<User> Query(){
        return studentDao.Query();
    }
}
