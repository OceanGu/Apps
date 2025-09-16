package com.rrhdyh.headline.dao;

import com.rrhdyh.headline.pojo.NewsUser;

public interface NewsUserDao {
    NewsUser findByUserName(String username);

    NewsUser findByUserId(Integer uid);

    int addUser(NewsUser newsUser);
}
