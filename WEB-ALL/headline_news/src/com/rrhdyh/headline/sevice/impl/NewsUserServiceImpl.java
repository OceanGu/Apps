package com.rrhdyh.headline.sevice.impl;

import com.rrhdyh.headline.dao.impl.NewsUserDaoImpl;
import com.rrhdyh.headline.pojo.NewsUser;
import com.rrhdyh.headline.sevice.NewsUserService;
import com.rrhdyh.headline.util.MD5Util;

public class NewsUserServiceImpl implements NewsUserService {
    private static NewsUserDaoImpl newsUserDao = new NewsUserDaoImpl();

    @Override
    public NewsUser findByUserName(String username) {
        return newsUserDao.findByUserName(username);
    }
    @Override
    public NewsUser findByUserId(Integer uid) {
        return newsUserDao.findByUserId(uid);
    }

    @Override
    public NewsUser checkUserName(String username) {
        return newsUserDao.findByUserName(username);
    }

    @Override
    public int addUser(NewsUser newsUser) {
        newsUser.setUerPwd(MD5Util.encrypt(newsUser.getUerPwd()));
        return newsUserDao.addUser(newsUser);
    }
}
