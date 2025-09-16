package com.rrhdyh.schedule.test;

import com.rrhdyh.schedule.dao.SysScheduleDao;
import com.rrhdyh.schedule.dao.impl.SysScheduleDaoImpl;
import com.rrhdyh.schedule.pojo.SysSchedule;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLException;
import java.util.List;

public class testImpl {
    private SysScheduleDao ssi;
    @BeforeClass
    public void init(){
        ssi=new SysScheduleDaoImpl();
    }
//    @Test
//    public void testQuerAll() throws SQLException {
//        List<SysSchedule> all = ssi.findAll();
//        System.out.println(all);
//    }
    @Test
    public void testAdd(){
        SysSchedule sysSchedule = new SysSchedule(null,1111,"生活记录",0);
        int i = ssi.addSchedule(sysSchedule);
        System.out.println(i);
    }
}
