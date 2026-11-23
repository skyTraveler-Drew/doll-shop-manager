package com.dollshop.dollshopmanager.controller;

import com.dollshop.dollshopmanager.common.Result;
import com.dollshop.dollshopmanager.dto.response.CategoryVo;
import com.dollshop.dollshopmanager.entity.Category;
import com.dollshop.dollshopmanager.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/categories")
@Tag(name = "分类接口")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    @Operation(summary = "获取启用分类列表")
    public Result<List<CategoryVo>> list() {
        List<Category> list = categoryService.listOnShelf();
        List<CategoryVo> voList = list.stream().map(c -> {
            CategoryVo vo = new CategoryVo();
            vo.setId(c.getId());
            vo.setParentId(c.getParentId());
            vo.setCategoryName(c.getCategoryName());
            vo.setSort(c.getSort());
            vo.setStatus(c.getStatus());
            return vo;
        }).toList();
        return Result.success(voList);
    }
}
