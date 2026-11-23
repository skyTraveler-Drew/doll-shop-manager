package com.dollshop.dollshopmanager.config;

import com.dollshop.dollshopmanager.common.AuthConstants;
import com.dollshop.dollshopmanager.common.ResultCode;
import com.dollshop.dollshopmanager.exception.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Object userId = request.getSession().getAttribute(AuthConstants.SESSION_USER_ID);
        if (userId == null) {
            throw new BusinessException(ResultCode.NOT_LOGIN, "未登录或登录已过期");
        }
        return true;
    }
}
