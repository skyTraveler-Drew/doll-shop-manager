package com.dollshop.dollshopmanager.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemVo {

    private Long id;

    private Long productId;

    private String productName;

    private BigDecimal salePrice;

    private Integer buyNum;

    /**
     * 小计金额 = 售价 × 数量
     */
    private BigDecimal subtotal;
}
