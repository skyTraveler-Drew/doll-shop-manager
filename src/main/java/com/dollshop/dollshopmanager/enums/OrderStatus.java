package com.dollshop.dollshopmanager.enums;

import lombok.Getter;

/**
 * 订单状态枚举：1待付款，2已支付，3已完成，4用户取消，5超时取消
 */
@Getter
public enum OrderStatus {

    PENDING_PAYMENT(1, "待付款"),
    PAID(2, "已支付"),
    COMPLETED(3, "已完成"),
    USER_CANCELLED(4, "用户取消"),
    TIMEOUT_CANCELLED(5, "超时取消");

    private final Integer code;
    private final String desc;

    OrderStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static OrderStatus fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (OrderStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return null;
    }

    public static String descOf(Integer code) {
        OrderStatus status = fromCode(code);
        return status == null ? "" : status.getDesc();
    }
}
