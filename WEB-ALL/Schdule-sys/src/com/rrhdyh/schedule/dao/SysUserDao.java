package com.rrhdyh.schedule.dao;

import com.rrhdyh.schedule.pojo.SysUser;

/**
 * Data access object
 * 数据访问对象该类中用于定义针对表格的CRUD的方法
 * DA0层一殷需要定义接口和实现类*/
public interface SysUserDao {
    /**
     * 向数据库增加一条用户记录的方法
     * @param name 注册的用户名
     * @param pwd 密文密码
     * @return 返回影响的行数
     */
    int addUser(String name,String pwd);
    /**
     * 从数据库查询用户的完整信息
     * @param username
     * @return
     */
    SysUser loginCheck(String username);
}
