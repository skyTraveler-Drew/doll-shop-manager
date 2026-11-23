package com.dollshop.dollshopmanager.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class OrderDetailVo extends OrderVo {

    /**
     * 订单明细列表
     */
    private List<OrderItemVo> items;
}
