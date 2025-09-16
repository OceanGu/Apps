package com.rrhdyh.schedule.service;

import com.rrhdyh.schedule.pojo.SysUser;

/**
 * user表格的业务功能
 */
public interface SysUserService {
     /**
      * 注册用户的方法
      * @param username 用户名
      * @param password 明文密码
      * @return 注册成功返回1，否则返回0
      */
     int register(String username, String password);

     /**
      * 接收用户登录的请求，完成登录业务的业务接口
      * @param username
      * @return 找到了返回用户对象，找不到返回null
      */
     SysUser login(String username);


}
