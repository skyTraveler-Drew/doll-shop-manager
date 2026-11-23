package com.dollshop.dollshopmanager.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.dollshop.dollshopmanager.common.ResultCode;
import com.dollshop.dollshopmanager.entity.Product;
import com.dollshop.dollshopmanager.exception.BusinessException;
import com.dollshop.dollshopmanager.mapper.ProductMapper;
import com.dollshop.dollshopmanager.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl extends CrudRepository<ProductMapper, Product> implements ProductService {

    @Override
    public List<Product> listProducts(Long categoryId) {
        QueryWrapper<Product> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1);
        if (categoryId != null) {
            wrapper.eq("category_id", categoryId);
        }
        wrapper.orderByDesc("create_time");
        return this.list(wrapper);
    }

    @Override
    public Product getProductDetail(Long id) {
        Product product = this.getById(id);
        if (product == null) {
            throw new BusinessException(ResultCode.PRODUCT_NOT_FOUND, "商品不存在或已下架");
        }
        return product;
    }
}
