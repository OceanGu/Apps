package org.example.Controller;

import org.example.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("user")
public class usercontroller {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @RequestMapping("get")
    @ResponseBody
    public User get(){
        return new User();
    }
    @RequestMapping("alluser")
    @ResponseBody
    public List<User> queryall(){
        String sql="select * from user";
        List<User> query = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
        return query;
    }
}
