package com.dollshop.dollshopmanager.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.repository.IRepository;
import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.dollshop.dollshopmanager.common.ResultCode;
import com.dollshop.dollshopmanager.dto.request.UserLoginDto;
import com.dollshop.dollshopmanager.dto.request.UserRegisterDto;
import com.dollshop.dollshopmanager.entity.User;
import com.dollshop.dollshopmanager.exception.BusinessException;
import com.dollshop.dollshopmanager.mapper.UserMapper;
import com.dollshop.dollshopmanager.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends CrudRepository<UserMapper, User> implements UserService {

    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(BCryptPasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(UserRegisterDto dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank()
                || dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "用户名或密码不能为空");
        }
        if (this.count(new QueryWrapper<User>().eq("username", dto.getUsername())) > 0) {
            throw new BusinessException(ResultCode.USER_EXIST, "用户名已存在");
        }
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhone(dto.getPhone() == null ? "" : dto.getPhone());
        String nickname = dto.getNickname();
        user.setNickname(nickname == null || nickname.isBlank() ? dto.getUsername() : nickname);
        user.setAvatar("");
        user.setStatus(1);
        this.save(user);
        return user;
    }

    @Override
    public User login(UserLoginDto dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank()
                || dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "用户名或密码不能为空");
        }
        User user = this.getOne(new QueryWrapper<User>().eq("username", dto.getUsername()));
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND, "用户不存在");
        }
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_ERROR, "密码错误");
        }
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new BusinessException(ResultCode.STATUS_DISABLED, "账号已被禁用");
        }
        return user;
    }
}
