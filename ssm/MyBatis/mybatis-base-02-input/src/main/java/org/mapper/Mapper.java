package org.example.Mapper;

import org.apache.ibatis.annotations.Param;
import org.example.Employee;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface Mapper {
    Employee queryById(Integer id);
    int  deleteById(Integer id);
    List<Employee> queryBySalary(Double salary);

    List<Employee> queryBySalaryName(@Param("a")Double salary,@Param("b") String name);
    int  insertEmp(Employee employee);
    int  updateEmp(Employee employee);
    int  insertEmpMap(Map<String,Objects> data);//key name
//    查询单挑数据哦
    Map<String, Objects> queryByid(Integer id);

//    批量查询
    List<Employee> queryBatch(@Param("ids")List<Integer> ids);
//    批量修改
    int  deleteBatch(@Param("ids") List<Integer> ids);
    int insertBatch(@Param("employees")List<Employee> employees);
    int updateBatch(@Param("employees")List<Employee> employees);

}
