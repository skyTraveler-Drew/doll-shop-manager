package com.dollshop.dollshopmanager.controller;

import com.dollshop.dollshopmanager.common.AuthConstants;
import com.dollshop.dollshopmanager.common.Result;
import com.dollshop.dollshopmanager.dto.request.UserLoginDto;
import com.dollshop.dollshopmanager.dto.request.UserRegisterDto;
import com.dollshop.dollshopmanager.dto.response.UserVo;
import com.dollshop.dollshopmanager.entity.User;
import com.dollshop.dollshopmanager.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@Tag(name = "认证接口")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @Operation(summary = "注册")
    public Result<UserVo> register(@RequestBody UserRegisterDto dto, HttpSession session) {
        User user = userService.register(dto);
        session.setAttribute(AuthConstants.SESSION_USER_ID, user.getId());
        return Result.success(toVo(user));
    }

    @PostMapping("/login")
    @Operation(summary = "登录")
    public Result<UserVo> login(@RequestBody UserLoginDto dto, HttpSession session) {
        User user = userService.login(dto);
        session.setAttribute(AuthConstants.SESSION_USER_ID, user.getId());
        return Result.success(toVo(user));
    }

    @PostMapping("/logout")
    @Operation(summary = "退出登录")
    public Result<Void> logout(HttpSession session) {
        session.invalidate();
        return Result.success();
    }

    private UserVo toVo(User user) {
        UserVo vo = new UserVo();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setNickname(user.getNickname());
        vo.setPhone(user.getPhone());
        vo.setAvatar(user.getAvatar());
        vo.setStatus(user.getStatus());
        return vo;
    }
}
