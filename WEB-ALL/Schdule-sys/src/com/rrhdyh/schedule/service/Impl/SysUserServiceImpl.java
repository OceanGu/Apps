package com.rrhdyh.schedule.service.Impl;

import com.rrhdyh.schedule.dao.impl.SysUserDaoImpl;
import com.rrhdyh.schedule.pojo.SysUser;
import com.rrhdyh.schedule.service.SysUserService;
import com.rrhdyh.schedule.util.MD5Util;

/**
 *
 */
public class SysUserServiceImpl implements SysUserService {

    @Override
    public int register(String username, String password) {
//        将用户的明文密码转换为密文
        String pwd = MD5Util.encrypt(password);
//        调用dao将注册信息存入数据库，返回存储的结果
        SysUserDaoImpl sysUserDao = new SysUserDaoImpl();
        int i = sysUserDao.addUser(username, pwd);
        return i;
    }

    @Override
    public SysUser login(String username) {
        SysUserDaoImpl sysUserDao = new SysUserDaoImpl();
        return sysUserDao.loginCheck(username);
    }


}
