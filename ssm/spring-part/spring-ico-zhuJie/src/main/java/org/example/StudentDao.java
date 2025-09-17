package org.example;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class StudentDao {
    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public List<User> Query(){
        String sql="select id,name,gender,age,class as clazz from students";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }
}
