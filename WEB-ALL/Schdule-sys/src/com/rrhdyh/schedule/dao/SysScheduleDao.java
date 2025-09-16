package com.rrhdyh.schedule.dao;

import com.rrhdyh.schedule.pojo.SysSchedule;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 */
public interface SysScheduleDao {
    /**
     *用于给数据库添加日程记录
     * @param ss 日程记录的SysSchedule实体类对象的形参
     * @return add成功返回数据库中的日程记录的行数，失败返回0，大于0说明成功
     */
    int addSchedule(SysSchedule ss);

    /**
     * 删除一条schedule数据
     * @param sid 删除的事件对应的编号
     * @return 成功返回1，失败返回0
     */
    int delete(Integer sid);

    /**
     * 查询sys_schedule中所有的数据
     * @return
     */
    List<SysSchedule> findall(Integer uid) throws SQLException;
}
