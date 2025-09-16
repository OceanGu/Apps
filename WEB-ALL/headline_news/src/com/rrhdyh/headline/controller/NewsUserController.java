package com.rrhdyh.headline.controller;

import com.rrhdyh.headline.common.Result;
import com.rrhdyh.headline.common.ResultCodeEnum;
import com.rrhdyh.headline.dao.impl.NewsUserDaoImpl;
import com.rrhdyh.headline.pojo.NewsUser;
import com.rrhdyh.headline.sevice.impl.NewsUserServiceImpl;
import com.rrhdyh.headline.util.JwtHelper;
import com.rrhdyh.headline.util.MD5Util;
import com.rrhdyh.headline.util.WebUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/user/*")
public class NewsUserController extends BaseController{
    private  static final NewsUserServiceImpl newsUserService = new NewsUserServiceImpl();
    protected void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        NewsUser newsUser = WebUtil.readJson(req, NewsUser.class);
        Result result=null;
        NewsUser user=newsUserService.findByUserName(newsUser.getUsername());
        if(user==null){
            result=Result.build("", ResultCodeEnum.USERNAME_ERROR);
        }else{
            if(user.getUerPwd().equals(MD5Util.encrypt(newsUser.getUerPwd()))){
                result=Result.build(JwtHelper.createToken(Long.valueOf(user.getUid())), ResultCodeEnum.SUCCESS);
            }else {
                result=Result.build("", ResultCodeEnum.PASSWORD_ERROR);
            }
        }
        WebUtil.writejson(result,resp);
    }
    /**
     * 接收token,根据token查询完整用户信息
     * @param req
     * @param resp
     * @throws Exception
     */
    protected void getUserInfo(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String token = req.getHeader("token");
        Integer userId = Math.toIntExact(JwtHelper.getUserId(token));
        NewsUser user = newsUserService.findByUserId(userId);
        Result result=null;
        if(user==null){
            result=Result.build("", ResultCodeEnum.NOT_LOGIN);
        }else{
            result=Result.build(user, ResultCodeEnum.SUCCESS);
        }
        WebUtil.writejson(result,resp);
    }

    /**
     * 注册的时候，通过用户名检查用户是否已经存在
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void checkUserName(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        NewsUser user= newsUserService.checkUserName(username);
        Result result=null;
        if(user==null){
            result=Result.build("", ResultCodeEnum.SUCCESS);
        }else{
            result=Result.build(user, ResultCodeEnum.USERNAME_USED);
        }
        WebUtil.writejson(result,resp);
    }

    /**
     *注册用户，存入数据库前检查用户名，没被占用就存入，响应成功，否则相应失败
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void regist(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        NewsUser newsUser = WebUtil.readJson(req, NewsUser.class);
        Result result=null;
        NewsUser user=newsUserService.findByUserName(newsUser.getUsername());
        if(user==null){
            int i = newsUserService.addUser(newsUser);
            if(i>0)
                result=Result.build("", ResultCodeEnum.USERNAME_ERROR);
        }else{
            result=Result.build("", ResultCodeEnum.USERNAME_USED);
        }
        WebUtil.writejson(result,resp);
    }
}
