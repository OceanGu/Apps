package org.example.Mapper;

import org.example.Teacher;

public interface TeacherMapper {
    int insertTeach(Teacher teacher);
    Teacher queryById(String id);
}
