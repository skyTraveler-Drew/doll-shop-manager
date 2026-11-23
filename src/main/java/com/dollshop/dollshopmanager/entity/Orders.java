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
 * 订单主表（收货地址文本快照，订单状态机）
 */
@Data
@TableName("orders")
public class Orders {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 订单唯一编号
     */
    private String orderNo;

    /**
     * 下单用户ID，逻辑关联user
     */
    private Long userId;

    /**
     * 订单总金额（下单锁定）
     */
    private BigDecimal totalAmount;

    /**
     * 下单时收货人姓名快照
     */
    private String receiverName;

    /**
     * 下单时手机号快照
     */
    private String receiverPhone;

    /**
     * 下单时完整地址快照
     */
    private String addressText;

    /**
     * 订单状态：1待付款，2已支付，3已完成，4用户取消，5超时取消
     */
    private Integer orderStatus;

    /**
     * 支付时间
     */
    private LocalDateTime payTime;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
