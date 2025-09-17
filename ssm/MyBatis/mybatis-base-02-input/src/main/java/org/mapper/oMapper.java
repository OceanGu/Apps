package org.douBiao.mapper;

import org.douBiao.Order;

import java.util.List;

public interface oMapper {
    /**
     * 根据id查询订单消息和对应的客户信息
     * @param id
     * @return
     */
    Order queryOrderById(Integer id);
}
