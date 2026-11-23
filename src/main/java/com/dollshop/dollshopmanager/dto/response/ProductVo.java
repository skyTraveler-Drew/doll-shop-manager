package com.dollshop.dollshopmanager.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductVo {
    private Long id;
    private Long categoryId;
    private String productName;
    private String description; // 对应数据库 product_desc，对外展示别名
    private BigDecimal purchasePrice;
    private BigDecimal salePrice;
    private Integer stockNum;
    private LocalDateTime stockInTime;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
