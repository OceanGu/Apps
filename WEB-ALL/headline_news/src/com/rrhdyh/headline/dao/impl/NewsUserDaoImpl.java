package com.rrhdyh.headline.dao.impl;

import com.rrhdyh.headline.dao.BaseDao;
import com.rrhdyh.headline.dao.NewsUserDao;
import com.rrhdyh.headline.pojo.NewsUser;

import java.sql.SQLException;
import java.util.List;

public class NewsUserDaoImpl extends BaseDao implements NewsUserDao {
    @Override
    public NewsUser findByUserName(String username) {
        String sql="select uid,username,user_pwd as userPwd,nick_name as nickName from news_user where username=?";
        try{
            List<NewsUser> objects = baseQuery(NewsUser.class, sql, username);
            if (null!=objects&&objects.size()>0)
                return objects.get(0);
            return null;
        } catch (SQLException e){
            System.out.println("登录查询出错！");
            throw new RuntimeException(e);
        }
    }

    @Override
    public NewsUser findByUserId(Integer uid) {
        String sql="select uid,username,user_pwd as userPwd,nick_name as nickName from news_user where uid=?";
        try{
            List<NewsUser> objects = baseQuery(NewsUser.class, sql, uid);
            if (null!=objects&&objects.size()>0)
                return objects.get(0);
            return null;
        } catch (SQLException e){
            System.out.println("查询用户信息出错！");
            throw new RuntimeException(e);
        }
    }

    @Override
    public int addUser(NewsUser newsUser) {
        String sql="INSERT INTO news_user VALUE(DEFAULT,?,?,?)";
        return baseUpdate(sql,newsUser.getUsername(),newsUser.getUerPwd(),newsUser.getNickNmae());
    }
}
