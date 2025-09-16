package com.rrhdyh.schedule.dao.impl;

import com.rrhdyh.schedule.dao.BaseDao;
import com.rrhdyh.schedule.dao.SysScheduleDao;
import com.rrhdyh.schedule.pojo.SysSchedule;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SysScheduleDaoImpl extends BaseDao implements SysScheduleDao {
    @Override
    public int addSchedule(SysSchedule ss) {
//        String sql="INSERT INTO sys_schedule VALUES(default ,?, ?, ?) ON DUPLICATE KEY UPDATE uid = VALUES(uid), " +
//                "title = VALUES(title),completed = VALUES(completed)";
        String sql="";
        if (ss.getSid() == null) {
            // 插入新记录
             sql = "INSERT INTO sys_schedule (uid, title, completed) VALUES (?, ?, ?)";
            return baseUpdatepk(sql, ss.getUid(), ss.getTitle(), ss.getCompleted());
            // 执行插入操作，不包含 sid，让数据库自动生成
        } else {
            // 更新现有记录
            sql = "UPDATE sys_schedule SET uid = ?, title = ?, completed = ? WHERE sid = ?";
            return baseUpdate(sql, ss.getUid(), ss.getTitle(), ss.getCompleted(),ss.getSid());
            // 执行更新操作，包含 sid 作为 WHERE 条件
        }

    }
    @Override
    public int delete(Integer sid) {
        String sql="DELETE FROM sys_schedule WHERE sid=?";
        return baseUpdate(sql, sid);
    }

    @Override
    public List<SysSchedule> findall(Integer uid) throws SQLException {
        return baseQuery(SysSchedule.class, "select sid,uid,title,completed from sys_schedule where uid=?",uid);
    }


}
