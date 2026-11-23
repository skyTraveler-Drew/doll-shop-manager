package com.dollshop.dollshopmanager.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.dollshop.dollshopmanager.common.ResultCode;
import com.dollshop.dollshopmanager.dto.response.OrderDetailVo;
import com.dollshop.dollshopmanager.dto.response.OrderItemVo;
import com.dollshop.dollshopmanager.dto.response.OrderVo;
import com.dollshop.dollshopmanager.entity.OrderItem;
import com.dollshop.dollshopmanager.entity.Orders;
import com.dollshop.dollshopmanager.enums.OrderStatus;
import com.dollshop.dollshopmanager.exception.BusinessException;
import com.dollshop.dollshopmanager.mapper.OrderItemMapper;
import com.dollshop.dollshopmanager.mapper.OrdersMapper;
import com.dollshop.dollshopmanager.service.OrdersService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersServiceImpl extends CrudRepository<OrdersMapper, Orders> implements OrdersService {

    private final OrderItemMapper orderItemMapper;

    public OrdersServiceImpl(OrderItemMapper orderItemMapper) {
        this.orderItemMapper = orderItemMapper;
    }

    @Override
    public List<OrderVo> listMyOrders(Long userId) {
        List<Orders> orders = this.list(new QueryWrapper<Orders>()
                .eq("user_id", userId).orderByDesc("create_time"));
        return orders.stream().map(this::toVo).toList();
    }

    @Override
    public OrderDetailVo getOrderDetail(Long userId, Long orderId) {
        Orders order = this.getById(orderId);
        if (order == null || !order.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND, "订单不存在");
        }
        List<OrderItem> items = orderItemMapper.selectList(
                new QueryWrapper<OrderItem>().eq("order_id", orderId));
        OrderDetailVo detail = new OrderDetailVo();
        copyBase(toVo(order), detail);
        detail.setItems(items.stream().map(this::toItemVo).toList());
        return detail;
    }

    private OrderVo toVo(Orders order) {
        OrderVo vo = new OrderVo();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setUserId(order.getUserId());
        vo.setTotalAmount(order.getTotalAmount());
        vo.setReceiverName(order.getReceiverName());
        vo.setReceiverPhone(order.getReceiverPhone());
        vo.setAddressText(order.getAddressText());
        vo.setOrderStatus(order.getOrderStatus());
        vo.setOrderStatusDesc(OrderStatus.descOf(order.getOrderStatus()));
        vo.setPayTime(order.getPayTime());
        vo.setCreateTime(order.getCreateTime());
        return vo;
    }

    private void copyBase(OrderVo source, OrderDetailVo target) {
        target.setId(source.getId());
        target.setOrderNo(source.getOrderNo());
        target.setUserId(source.getUserId());
        target.setTotalAmount(source.getTotalAmount());
        target.setReceiverName(source.getReceiverName());
        target.setReceiverPhone(source.getReceiverPhone());
        target.setAddressText(source.getAddressText());
        target.setOrderStatus(source.getOrderStatus());
        target.setOrderStatusDesc(source.getOrderStatusDesc());
        target.setPayTime(source.getPayTime());
        target.setCreateTime(source.getCreateTime());
    }

    private OrderItemVo toItemVo(OrderItem item) {
        OrderItemVo vo = new OrderItemVo();
        vo.setProductId(item.getProductId());
        vo.setProductName(item.getProductName());
        vo.setProductPrice(item.getProductPrice());
        vo.setBuyNum(item.getBuyNum());
        vo.setSubAmount(item.getSubAmount());
        return vo;
    }
}
