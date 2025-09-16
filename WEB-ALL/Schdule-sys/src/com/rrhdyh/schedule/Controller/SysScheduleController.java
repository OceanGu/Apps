package com.rrhdyh.schedule.Controller;

import com.rrhdyh.schedule.common.Result;
import com.rrhdyh.schedule.common.ResultCodeEnum;
import com.rrhdyh.schedule.dao.impl.SysScheduleDaoImpl;
import com.rrhdyh.schedule.dao.impl.SysUserDaoImpl;
import com.rrhdyh.schedule.pojo.SysSchedule;
import com.rrhdyh.schedule.pojo.SysUser;
import com.rrhdyh.schedule.util.WebUtil;
import jakarta.servlet.annotation.WebServlet;
import lombok.SneakyThrows;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.lang.reflect.Method;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/schedule/*")
public class SysScheduleController extends BaseController {
    protected void findall(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException {
        System.out.println("findall");
        SysUser sysUser = WebUtil.readJson(req, SysUser.class);
        SysScheduleDaoImpl sysScheduleDao = new SysScheduleDaoImpl();
        List<SysSchedule> schedules=sysScheduleDao.findall(sysUser.getUid());
        WebUtil.writejson(Result.build(schedules, ResultCodeEnum.SUCCESS),resp);
    }
    protected void save(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        System.out.println("save");
        SysSchedule sysSchedule = WebUtil.readJson(req, SysSchedule.class);
        SysScheduleDaoImpl sysScheduleDao = new SysScheduleDaoImpl();
        int i = sysScheduleDao.addSchedule(sysSchedule);
        if(i>0){
            if(sysSchedule.getSid()==null)
                WebUtil.writejson(Result.build(i,ResultCodeEnum.SUCCESS),resp);
            else
                WebUtil.writejson(Result.build(sysSchedule.getSid(),ResultCodeEnum.SUCCESS),resp);
        }else {
            WebUtil.writejson(Result.build(null,ResultCodeEnum.USERNAME_ERROR),resp);
        }
    }
    protected void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        System.out.println("delete");
        SysSchedule sysSchedule = WebUtil.readJson(req, SysSchedule.class);
        SysScheduleDaoImpl sysScheduleDao = new SysScheduleDaoImpl();
        int i = sysScheduleDao.delete(sysSchedule.getSid());
        if(i>0){
            WebUtil.writejson(Result.build(null,ResultCodeEnum.SUCCESS),resp);
        }else {
            WebUtil.writejson(Result.build(null,ResultCodeEnum.USERNAME_ERROR),resp);
        }
    }
//    protected void add(HttpServletRequest req, HttpServletResponse resp) {
//        System.out.println("add");
//    }
}
