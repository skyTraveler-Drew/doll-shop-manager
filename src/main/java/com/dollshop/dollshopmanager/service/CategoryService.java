package com.dollshop.dollshopmanager.service;

import com.baomidou.mybatisplus.extension.repository.IRepository;
import com.dollshop.dollshopmanager.entity.Category;

import java.util.List;

public interface CategoryService extends IRepository<Category> {

    /**
     * 查询启用状态的分类列表
     */
    List<Category> listOnShelf();
}
