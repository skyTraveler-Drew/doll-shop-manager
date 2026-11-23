package com.dollshop.dollshopmanager.util;

import com.dollshop.dollshopmanager.common.AuthConstants;
import com.dollshop.dollshopmanager.common.ResultCode;
import com.dollshop.dollshopmanager.exception.BusinessException;
import jakarta.servlet.http.HttpSession;

public final class SessionUtil {

    private SessionUtil() {
    }

    public static Long getUserId(HttpSession session) {
        Object userId = session.getAttribute(AuthConstants.SESSION_USER_ID);
        if (userId == null) {
            throw new BusinessException(ResultCode.NOT_LOGIN, "未登录或登录已过期");
        }
        return (Long) userId;
    }
}
