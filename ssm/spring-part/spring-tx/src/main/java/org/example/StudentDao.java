package org.example;

import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository(value = "studentDao")
public class StudentDao {
    private JdbcTemplate jdbcTemplate;

    @Resource
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public List<User> Query(){
        String sql="select id,name,gender,age,class as clazz from students";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }
}
