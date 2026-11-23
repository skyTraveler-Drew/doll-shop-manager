package com.dollshop.dollshopmanager.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("product")
public class Product {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 分类ID，逻辑关联category
     */
    private Long categoryId;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 进货成本价
     */
    private BigDecimal purchasePrice;

    /**
     * 对外销售价（下单锁定此价格）
     */
    private BigDecimal salePrice;

    /**
     * 当前可用库存数量
     */
    private Integer stockNum;

    /**
     * 最近入库时间
     */
    private LocalDateTime stockInTime;

    /**
     * 商品描述
     */
    @TableField("product_desc")
    private String productDesc;

    /**
     * 商品状态：0下架，1上架
     */
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
