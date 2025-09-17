package com.rhy.service;

import com.rhy.mapper.EmpMapper;
import com.rhy.pojo.Employee;
import jakarta.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class service {
    @Resource
    private EmpMapper empMapper;
    public List<Employee> getall() {
        return empMapper.queryall();
    }
}
