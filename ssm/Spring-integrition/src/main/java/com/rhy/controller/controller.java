package com.rhy.controller;

import com.rhy.pojo.Employee;
import com.rhy.service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//@Slf4j
@RestController
@RequestMapping("/employee")
public class controller {
    @Autowired
    private service service;
    @RequestMapping("all")
    public List<Employee> getall(){
        System.out.println("getall");
        return service.getall();
    }
}
