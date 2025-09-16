package com.rrhdyh.schedule.dao.impl;

import com.rrhdyh.schedule.dao.BaseDao;
import com.rrhdyh.schedule.dao.SysUserDao;
import com.rrhdyh.schedule.pojo.SysUser;

import java.sql.SQLException;
import java.util.List;

public class SysUserDaoImpl extends BaseDao implements SysUserDao {
    @Override
    public int addUser(String name, String pwd) {
        String sql="insert into sys_user values(DEFAULT,?,?)";
        return baseUpdate(sql,name,pwd);
    }

    @Override
    public SysUser loginCheck(String username) {
        String sql="SELECT uid,username,user_pwd as userPwd FROM sys_user WHERE username=?";
        List<SysUser> list ;
        try {
            list =  baseQuery(SysUser.class, sql, username);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (list!=null && list.size() > 0) {
            System.out.println(list.get(0));
            return list.get(0);
        }
        else
            return null;
    }

}
