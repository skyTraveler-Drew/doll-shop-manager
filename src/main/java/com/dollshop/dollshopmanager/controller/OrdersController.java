package com.dollshop.dollshopmanager.controller;

import com.dollshop.dollshopmanager.common.Result;
import com.dollshop.dollshopmanager.dto.response.OrderDetailVo;
import com.dollshop.dollshopmanager.dto.response.OrderVo;
import com.dollshop.dollshopmanager.service.OrdersService;
import com.dollshop.dollshopmanager.util.SessionUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Tag(name = "订单接口")
public class OrdersController {

    private final OrdersService ordersService;

    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @GetMapping
    @Operation(summary = "我的订单列表")
    public Result<List<OrderVo>> list(HttpSession session) {
        Long userId = SessionUtil.getUserId(session);
        return Result.success(ordersService.listMyOrders(userId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "订单详情")
    public Result<OrderDetailVo> detail(@PathVariable Long id, HttpSession session) {
        Long userId = SessionUtil.getUserId(session);
        return Result.success(ordersService.getOrderDetail(userId, id));
    }
}
