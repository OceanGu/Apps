package com.rrhdyh.schedule.Controller;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.rrhdyh.schedule.common.ResultCodeEnum;
import com.rrhdyh.schedule.pojo.SysUser;
import com.rrhdyh.schedule.service.Impl.SysUserServiceImpl;
import com.rrhdyh.schedule.util.MD5Util;
import com.rrhdyh.schedule.util.WebUtil;
import jakarta.servlet.annotation.WebServlet;
import com.rrhdyh.schedule.common.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.BufferedReader;
import java.io.IOException;

import com.rrhdyh.schedule.common.Result;
@WebServlet("/user/*")
public class SysUserController extends BaseController {
    /**
     * 接收用户注册请求的业务处理方法(业务接口不是java中的interface )
     * @param req
     * @param resp
     */
    protected void regester(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        SysUserServiceImpl sysUserService = new SysUserServiceImpl();
        System.out.println("register");
        SysUser user = WebUtil.readJson(req, SysUser.class);
        System.out.println(user);
//        接收参数，
        String username = user.getUsername();
        String password = user.getUserPwd();
        System.out.println(username+"-"+password);
//        调用服务层方法，完成注册，
        int rows= sysUserService.register(username,password);
//        根据注册结果完成跳转
        if (rows>0){
//            resp.sendRedirect("/regesterSuccess.html");
            WebUtil.writejson(Result.ok(null),resp);
        }else {
//            resp.sendRedirect("/regesterError.html");
            WebUtil.writejson(Result.build(null,ResultCodeEnum.USERNAME_ERROR),resp);
        }
    }

    /**
     * 校验用户名登录和密码
     * @param req
     * @param resp
     * @throws IOException
     */
    protected void login(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        System.out.println("login");
        SysUser user = WebUtil.readJson(req, SysUser.class);
        String username = user.getUsername();
        String password = user.getUserPwd();
        System.out.println(username+"-"+password);
        String encrypt = MD5Util.encrypt(password);
//        System.out.println(encrypt);
        SysUserServiceImpl sysUserService = new SysUserServiceImpl();
        SysUser sysUser = sysUserService.login(username);
        if (null==sysUser){
            System.out.println("用户不存在");
//            resp.sendRedirect("/loginUsernameError.html");
            WebUtil.writejson(Result.build(null,ResultCodeEnum.USERNAME_ERROR),resp);
        }else if (!encrypt.equals(sysUser.getUserPwd())){
            System.out.println("密码错误");
            System.out.println(encrypt.equals(sysUser.getUserPwd()));
//            resp.sendRedirect("/loginUserpwdError.html");
            WebUtil.writejson(Result.build(null,ResultCodeEnum.PASSWORD_ERROR),resp);
        }else{
            System.out.println("正确返回");
            HttpSession session = req.getSession();
            System.out.println("login session id:"+session.getId());
            session.setAttribute("sysUser",sysUser);
//            resp.sendRedirect("/showSchedule.html");
            sysUser.setUserPwd("");
            WebUtil.writejson(Result.build(sysUser,ResultCodeEnum.SUCCESS),resp);
        }
    }

    /**
     * 检查用户名是否被占用
     * @param req
     * @param resp
     */
    protected void checkUserName(HttpServletRequest req, HttpServletResponse resp) {
        System.out.println("checkUserName");
        String username = req.getParameter("username");
        SysUserServiceImpl sysUserService = new SysUserServiceImpl();
        SysUser login = sysUserService.login(username);
        resp.setContentType("application/json;charset=utf-8");
        Result<String> result=new Result<>();
        if (login==null){
            System.out.println("用户名可用");
            result=Result.ok("可以使用");
        }else {
            System.out.println("用户名被占用");
            result=Result.build("已被使用",ResultCodeEnum.USERNAME_USED);
        }
        try {
            WebUtil.writejson(result,resp);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

//    protected void add(HttpServletRequest req, HttpServletResponse resp) {
//        System.out.println("add");
//    }
}
