package com.rrhdyh.headline.sevice;

import com.rrhdyh.headline.pojo.NewsUser;

public interface NewsUserService {
    /**
     * 根据用户名查询用户的pojo对象
     * @param username 用户名
     * @return 用户数据对应的pojo对象
     */
    public NewsUser findByUserName(String username);

    /**
     * 根据用户id查询用户信息
     * @param uid 要查询的用户id
     * @return 找到返回NewsUser对象,找不到返回null
     */
    public NewsUser findByUserId(Integer uid);

    public NewsUser checkUserName(String username);

    int addUser(NewsUser newsUser);
}
