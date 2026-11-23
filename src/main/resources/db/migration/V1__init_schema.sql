-- V1.0.0__create_m1_core_tables.sql
-- M1 前台核心 7 张业务表；无物理外键；统一审计字段；订单快照落地
-- MySQL 8.0 / InnoDB / utf8mb4；Flyway 自动执行

-- 1. 前台用户表 user（与 sys_user 账号完全隔离，两套登录体系）
CREATE TABLE `user` (
    `id`          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username`    VARCHAR(50)     NOT NULL COMMENT '前台账号，唯一',
    `password`    VARCHAR(100)    NOT NULL COMMENT '加密后的密码',
    `phone`       VARCHAR(20)     DEFAULT '' COMMENT '手机号',
    `nickname`    VARCHAR(50)     DEFAULT '' COMMENT '昵称',
    `avatar`      VARCHAR(255)    DEFAULT '' COMMENT '头像地址',
    `status`      TINYINT         NOT NULL DEFAULT 1 COMMENT '状态：0禁用，1正常',
    `create_time` DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uniq_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
  COMMENT='前台用户表（独立账号体系，与后台sys_user隔离）';

-- 2. 用户收货地址 user_address（仅下单选择，订单保存文本快照，不关联本表ID）
CREATE TABLE `user_address` (
    `id`            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id`       BIGINT UNSIGNED NOT NULL COMMENT '用户ID，逻辑关联user表',
    `receiver_name` VARCHAR(50)     NOT NULL COMMENT '收货人姓名',
    `receiver_phone` VARCHAR(20)    NOT NULL COMMENT '收货人手机号',
    `address_text`  VARCHAR(255)    NOT NULL COMMENT '完整收货地址',
    `is_default`    TINYINT         NOT NULL DEFAULT 0 COMMENT '是否默认地址：0否，1是',
    `create_time`   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
  COMMENT='用户收货地址表';

-- 3. 商品分类 category
CREATE TABLE `category` (
    `id`            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `parent_id`     BIGINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '父分类ID，0为一级分类',
    `category_name` VARCHAR(100)    NOT NULL COMMENT '分类名称',
    `sort`          INT             NOT NULL DEFAULT 0 COMMENT '排序权重',
    `status`        TINYINT         NOT NULL DEFAULT 1 COMMENT '状态：0禁用，1启用',
    `create_time`   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
  COMMENT='商品分类表';

-- 4. 商品表 product（含进价、售价、当前库存、入库时间）
CREATE TABLE `product` (
    `id`             BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `category_id`    BIGINT UNSIGNED NOT NULL COMMENT '分类ID，逻辑关联category',
    `product_name`   VARCHAR(200)    NOT NULL COMMENT '商品名称',
    `purchase_price` DECIMAL(10,2)   NOT NULL COMMENT '进货成本价',
    `sale_price`     DECIMAL(10,2)   NOT NULL COMMENT '对外销售价（下单锁定此价格）',
    `stock_num`      INT             NOT NULL DEFAULT 0 COMMENT '当前可用库存数量',
    `stock_in_time`  DATETIME        DEFAULT NULL COMMENT '最近入库时间',
    `product_desc`   TEXT            COMMENT '商品描述',
    `status`         TINYINT         NOT NULL DEFAULT 1 COMMENT '商品状态：0下架，1上架',
    `create_time`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_category_id` (`category_id`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
  COMMENT='商品主表（M1直接修改库存，入库流水二期实现）';

-- 5. 购物车项 cart_item
CREATE TABLE `cart_item` (
    `id`          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id`     BIGINT UNSIGNED NOT NULL COMMENT '用户ID，逻辑关联user',
    `product_id`  BIGINT UNSIGNED NOT NULL COMMENT '商品ID，逻辑关联product',
    `buy_num`     INT             NOT NULL DEFAULT 1 COMMENT '选购数量',
    `create_time` DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uniq_user_product` (`user_id`,`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
  COMMENT='购物车项表';

-- 6. 订单主表 orders（收货信息全文本快照，不关联地址表；完整订单状态机）
CREATE TABLE `orders` (
    `id`              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '订单主键ID',
    `order_no`        VARCHAR(32)     NOT NULL COMMENT '订单唯一编号',
    `user_id`         BIGINT UNSIGNED NOT NULL COMMENT '下单用户ID，逻辑关联user',
    `total_amount`    DECIMAL(12,2)   NOT NULL COMMENT '订单总金额（下单锁定）',
    `receiver_name`   VARCHAR(50)     NOT NULL COMMENT '下单时收货人姓名快照',
    `receiver_phone`  VARCHAR(20)     NOT NULL COMMENT '下单时手机号快照',
    `address_text`    VARCHAR(255)    NOT NULL COMMENT '下单时完整地址快照',
    `order_status`    TINYINT         NOT NULL DEFAULT 1 COMMENT '订单状态：1待付款，2已支付，3已完成，4用户取消，5超时取消',
    `pay_time`        DATETIME        DEFAULT NULL COMMENT '支付时间',
    `create_time`     DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间（用于30分钟超时判断）',
    `update_time`     DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uniq_order_no` (`order_no`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_order_status_create_time` (`order_status`,`create_time`) -- 定时任务扫描未支付超时订单
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
  COMMENT='订单主表（收货地址文本快照，订单状态机）';

-- 7. 订单明细表 order_item（价格快照，写入后永不更新）
CREATE TABLE `order_item` (
    `id`            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_id`      BIGINT UNSIGNED NOT NULL COMMENT '订单ID，逻辑关联orders',
    `product_id`    BIGINT UNSIGNED NOT NULL COMMENT '下单商品ID，逻辑关联product',
    `product_name`  VARCHAR(200)    NOT NULL COMMENT '下单时商品名称快照',
    `product_price` DECIMAL(10,2)   NOT NULL COMMENT '下单锁定成交价格，写入后永不更新',
    `buy_num`       INT             NOT NULL COMMENT '购买数量',
    `sub_amount`    DECIMAL(12,2)   NOT NULL COMMENT '小计金额',
    `create_time`   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
  COMMENT='订单明细（价格快照，记录一旦写入禁止更新）';