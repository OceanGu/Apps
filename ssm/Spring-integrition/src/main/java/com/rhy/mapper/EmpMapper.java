package com.rhy.mapper;

import com.rhy.pojo.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author Lenovo
* @description 针对表【t_emp】的数据库操作Mapper
* @createDate 2025-09-09 16:00:09
* @Entity com.rhy.pojo.TEmp
*/
@Repository
public interface EmpMapper {

    int deleteByPrimaryKey(Long id);

    int insert(Employee record);

    int insertSelective(Employee record);

    Employee selectByPrimaryKey(Long id);
    List<Employee> queryall();

    int updateByPrimaryKeySelective(Employee record);

    int updateByPrimaryKey(Employee record);

}
