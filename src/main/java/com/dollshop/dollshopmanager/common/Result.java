package com.dollshop.dollshopmanager.common;

import lombok.Data;

/**
 * 全局统一接口返回封装
 * @param <T> 业务数据泛型
 */
@Data
public class Result<T> {

    /**
     * 响应码：0代表成功；非0为业务错误码
     */
    private Integer code;

    /**
     * 提示信息
     */
    private String msg;

    /**
     * 返回业务数据
     */
    private T data;

    // ---------------- 静态工具方法 ----------------
    /**
     * 成功，带数据
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(0);
        result.setMsg("ok");
        result.setData(data);
        return result;
    }

    /**
     * 成功，无返回数据
     */
    public static <T> Result<T> success() {
        return success(null);
    }

    /**
     * 业务失败返回
     * @param code 错误码
     * @param msg 错误提示
     */
    public static <T> Result<T> fail(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }
}
