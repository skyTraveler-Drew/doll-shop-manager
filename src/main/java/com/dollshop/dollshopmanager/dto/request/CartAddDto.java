package com.dollshop.dollshopmanager.dto.request;

import lombok.Data;

@Data
public class CartAddDto {

    private Long productId;

    private Integer buyNum;
}
