package com.dollshop.dollshopmanager.service;

import com.baomidou.mybatisplus.extension.repository.IRepository;
import com.dollshop.dollshopmanager.entity.Product;

import java.util.List;

public interface ProductService extends IRepository<Product> {

    /**
     * 商品列表，可按分类筛选
     */
    List<Product> listProducts(Long categoryId);

    /**
     * 商品详情
     */
    Product getProductDetail(Long id);
}
