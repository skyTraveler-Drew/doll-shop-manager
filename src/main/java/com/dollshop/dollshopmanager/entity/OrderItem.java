package com.dollshop.dollshopmanager.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单明细（价格快照，记录一旦写入禁止更新）
 */
@Data
@TableName("order_item")
public class OrderItem {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 订单ID，逻辑关联orders
     */
    private Long orderId;

    /**
     * 下单商品ID，逻辑关联product
     */
    private Long productId;

    /**
     * 下单时商品名称快照
     */
    private String productName;

    /**
     * 下单锁定成交价格，写入后永不更新
     */
    private BigDecimal productPrice;

    /**
     * 购买数量
     */
    private Integer buyNum;

    /**
     * 小计金额
     */
    private BigDecimal subAmount;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
