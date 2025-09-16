package com.rrhdyh.schedule.test;
import com.rrhdyh.schedule.dao.BaseDao;
import com.rrhdyh.schedule.pojo.SysUser;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLException;
import java.util.List;

public class testbd {
    private BaseDao bd;
    @BeforeClass
    public void initBd(){
        bd=new BaseDao();
    }
//    @Test
    public void QueryUserNum() throws SQLException {
        String sql="select count(1) from sys_user";
        Long aLong = bd.baseQueryObject(Long.class, sql);//查询单行单列的数据
        System.out.println(aLong);
    }
//    @Test
    public  void   TestQuery() throws SQLException {
        String sql="select uid,username,user_pwd userPwd from sys_user";
        List<SysUser> objects = bd.baseQuery(SysUser.class, sql);
        for (SysUser object : objects) {
            System.out.println(object);
        }
    }
    @Test
    public void TestUpdate(){
        String sql="insert into sys_schedule values(DEFAULT,?,?,?)";
        int rows = bd.baseUpdate(sql, 1, "学习", 0);
        System.out.println("rows:"+rows);
    }
}
