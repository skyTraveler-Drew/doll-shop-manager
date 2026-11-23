package com.dollshop.dollshopmanager.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.dollshop.dollshopmanager.entity.Category;
import com.dollshop.dollshopmanager.mapper.CategoryMapper;
import com.dollshop.dollshopmanager.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl extends CrudRepository<CategoryMapper, Category> implements CategoryService {

    @Override
    public List<Category> listOnShelf() {
        QueryWrapper<Category> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1).orderByAsc("sort");
        return this.list(wrapper);
    }
}
