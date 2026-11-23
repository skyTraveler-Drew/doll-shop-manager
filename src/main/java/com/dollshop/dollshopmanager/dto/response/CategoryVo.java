package com.dollshop.dollshopmanager.dto.response;

import lombok.Data;

@Data
public class CategoryVo {

    private Long id;

    private Long parentId;

    private String categoryName;

    private Integer sort;

    private Integer status;
}
