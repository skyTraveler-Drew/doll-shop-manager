package com.dollshop.dollshopmanager.controller;

import com.dollshop.dollshopmanager.common.Result;
import com.dollshop.dollshopmanager.dto.response.ProductVo;
import com.dollshop.dollshopmanager.entity.Product;
import com.dollshop.dollshopmanager.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@Tag(name = "商品接口")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    @Operation(summary = "商品列表（可按分类筛选）")
    public Result<List<ProductVo>> list(@RequestParam(required = false) Long categoryId) {
        List<Product> productList = productService.listProducts(categoryId);
        List<ProductVo> voList = productList.stream().map(this::toVo).toList();
        return Result.success(voList);
    }

    @GetMapping("/{id}")
    @Operation(summary = "商品详情")
    public Result<ProductVo> detail(@PathVariable Long id) {
        Product product = productService.getProductDetail(id);
        return Result.success(toVo(product));
    }

    private ProductVo toVo(Product entity) {
        ProductVo vo = new ProductVo();
        vo.setId(entity.getId());
        vo.setCategoryId(entity.getCategoryId());
        vo.setProductName(entity.getProductName());
        vo.setDescription(entity.getProductDesc());
        vo.setPurchasePrice(entity.getPurchasePrice());
        vo.setSalePrice(entity.getSalePrice());
        vo.setStockNum(entity.getStockNum());
        vo.setStockInTime(entity.getStockInTime());
        vo.setStatus(entity.getStatus());
        vo.setCreateTime(entity.getCreateTime());
        vo.setUpdateTime(entity.getUpdateTime());
        return vo;
    }
}
