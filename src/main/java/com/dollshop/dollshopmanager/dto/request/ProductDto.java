// com.dollshop.dollshopmanager.dto.request.ProductReq
package com.dollshop.dollshopmanager.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDto {
    private Long categoryId;
    private String productName;
    private String description;
    private BigDecimal purchasePrice;
    private BigDecimal salePrice;
    private Integer stockNum;
    private Integer status;
}
