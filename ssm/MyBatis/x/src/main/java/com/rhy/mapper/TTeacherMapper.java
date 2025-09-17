package com.rhy.mapper;

import com.rhy.pojo.TTeacher;

/**
* @author Lenovo
* @description 针对表【t_teacher】的数据库操作Mapper
* @createDate 2025-09-06 13:13:22
* @Entity com.rhy.pojo.TTeacher
*/
public interface TTeacherMapper {

    int deleteByPrimaryKey(Long id);

    int insert(TTeacher record);

    int insertSelective(TTeacher record);

    TTeacher selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TTeacher record);

    int updateByPrimaryKey(TTeacher record);

}
