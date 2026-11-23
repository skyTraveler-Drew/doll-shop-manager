package com.dollshop.dollshopmanager.service;

import com.baomidou.mybatisplus.extension.repository.IRepository;
import com.dollshop.dollshopmanager.dto.request.UserLoginDto;
import com.dollshop.dollshopmanager.dto.request.UserRegisterDto;
import com.dollshop.dollshopmanager.entity.User;

public interface UserService extends IRepository<User> {

    /**
     * 注册，返回保存后的用户
     */
    User register(UserRegisterDto dto);

    /**
     * 登录，校验通过返回用户
     */
    User login(UserLoginDto dto);
}
