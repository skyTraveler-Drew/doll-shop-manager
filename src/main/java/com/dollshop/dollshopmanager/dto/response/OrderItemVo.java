package com.dollshop.dollshopmanager.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemVo {

    private Long productId;

    private String productName;

    private BigDecimal productPrice;

    private Integer buyNum;

    private BigDecimal subAmount;
}
