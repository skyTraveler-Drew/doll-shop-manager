package com.dollshop.dollshopmanager.dto.request;

import lombok.Data;

@Data
public class UserRegisterDto {

    private String username;

    private String password;

    private String phone;

    private String nickname;
}
