package com.dollshop.dollshopmanager.common;

/**
 * 统一业务错误码：0 成功，非 0 业务错误
 */
public final class ResultCode {

    private ResultCode() {
    }

    public static final int SUCCESS = 0;
    public static final int PARAM_ERROR = 1001;
    public static final int USER_EXIST = 1002;
    public static final int USER_NOT_FOUND = 1003;
    public static final int PASSWORD_ERROR = 1004;
    public static final int NOT_LOGIN = 1005;
    public static final int PRODUCT_NOT_FOUND = 1006;
    public static final int CART_NOT_FOUND = 1007;
    public static final int ORDER_NOT_FOUND = 1008;
    public static final int STOCK_NOT_ENOUGH = 1009;
    public static final int STATUS_DISABLED = 1010;
}
