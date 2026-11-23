package com.dollshop.dollshopmanager.dto.response;

import lombok.Data;

@Data
public class UserVo {

    private Long id;

    private String username;

    private String nickname;

    private String phone;

    private String avatar;

    private Integer status;
}
