package com.dollshop.dollshopmanager.service;

import com.baomidou.mybatisplus.extension.repository.IRepository;
import com.dollshop.dollshopmanager.dto.response.OrderDetailVo;
import com.dollshop.dollshopmanager.dto.response.OrderVo;
import com.dollshop.dollshopmanager.entity.Orders;

import java.util.List;

public interface OrdersService extends IRepository<Orders> {

    /**
     * 我的订单列表
     */
    List<OrderVo> listMyOrders(Long userId);

    /**
     * 订单详情（含明细）
     */
    OrderDetailVo getOrderDetail(Long userId, Long orderId);
}
