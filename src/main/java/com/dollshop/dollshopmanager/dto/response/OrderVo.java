package com.dollshop.dollshopmanager.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderVo {

    private Long id;

    private String orderNo;

    private Long userId;

    private BigDecimal totalAmount;

    private String receiverName;

    private String receiverPhone;

    private String addressText;

    private Integer orderStatus;

    private String orderStatusDesc;

    private LocalDateTime payTime;

    private LocalDateTime createTime;
}
