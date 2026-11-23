package com.dollshop.dollshopmanager.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.dollshop.dollshopmanager.common.ResultCode;
import com.dollshop.dollshopmanager.dto.request.CartAddDto;
import com.dollshop.dollshopmanager.dto.request.CartUpdateDto;
import com.dollshop.dollshopmanager.dto.response.CartItemVo;
import com.dollshop.dollshopmanager.entity.CartItem;
import com.dollshop.dollshopmanager.entity.Product;
import com.dollshop.dollshopmanager.exception.BusinessException;
import com.dollshop.dollshopmanager.mapper.CartItemMapper;
import com.dollshop.dollshopmanager.mapper.ProductMapper;
import com.dollshop.dollshopmanager.service.CartItemService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartItemServiceImpl extends CrudRepository<CartItemMapper, CartItem> implements CartItemService {

    private final ProductMapper productMapper;

    public CartItemServiceImpl(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    @Override
    public List<CartItemVo> listCartItems(Long userId) {
        List<CartItem> items = this.list(new QueryWrapper<CartItem>()
                .eq("user_id", userId).orderByDesc("update_time"));
        List<CartItemVo> voList = new ArrayList<>();
        for (CartItem item : items) {
            Product product = productMapper.selectById(item.getProductId());
            if (product == null || product.getStatus() == null || product.getStatus() == 0) {
                continue;
            }
            voList.add(toVo(item, product));
        }
        return voList;
    }

    @Override
    public void addCartItem(Long userId, CartAddDto dto) {
        if (dto.getProductId() == null || dto.getBuyNum() == null || dto.getBuyNum() <= 0) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "商品或购买数量不合法");
        }
        Product product = productMapper.selectById(dto.getProductId());
        if (product == null || product.getStatus() == null || product.getStatus() == 0) {
            throw new BusinessException(ResultCode.PRODUCT_NOT_FOUND, "商品不存在或已下架");
        }
        checkStock(product, dto.getBuyNum());

        CartItem exist = this.getOne(new QueryWrapper<CartItem>()
                .eq("user_id", userId).eq("product_id", dto.getProductId()));
        if (exist != null) {
            int newNum = exist.getBuyNum() + dto.getBuyNum();
            checkStock(product, newNum);
            exist.setBuyNum(newNum);
            this.updateById(exist);
        } else {
            CartItem item = new CartItem();
            item.setUserId(userId);
            item.setProductId(dto.getProductId());
            item.setBuyNum(dto.getBuyNum());
            this.save(item);
        }
    }

    @Override
    public void updateCartItem(Long userId, Long itemId, CartUpdateDto dto) {
        if (dto.getBuyNum() == null || dto.getBuyNum() <= 0) {
            throw new BusinessException(ResultCode.PARAM_ERROR, "购买数量不合法");
        }
        CartItem item = getOwnedItem(userId, itemId);
        Product product = productMapper.selectById(item.getProductId());
        if (product == null) {
            throw new BusinessException(ResultCode.PRODUCT_NOT_FOUND, "商品不存在");
        }
        checkStock(product, dto.getBuyNum());
        item.setBuyNum(dto.getBuyNum());
        this.updateById(item);
    }

    @Override
    public void removeCartItem(Long userId, Long itemId) {
        CartItem item = getOwnedItem(userId, itemId);
        this.removeById(item.getId());
    }

    private CartItem getOwnedItem(Long userId, Long itemId) {
        CartItem item = this.getById(itemId);
        if (item == null || !item.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.CART_NOT_FOUND, "购物车项不存在");
        }
        return item;
    }

    private void checkStock(Product product, int buyNum) {
        if (product.getStockNum() == null || product.getStockNum() < buyNum) {
            throw new BusinessException(ResultCode.STOCK_NOT_ENOUGH, "商品库存不足");
        }
    }

    private CartItemVo toVo(CartItem item, Product product) {
        CartItemVo vo = new CartItemVo();
        vo.setId(item.getId());
        vo.setProductId(product.getId());
        vo.setProductName(product.getProductName());
        vo.setSalePrice(product.getSalePrice());
        vo.setBuyNum(item.getBuyNum());
        vo.setSubtotal(product.getSalePrice().multiply(BigDecimal.valueOf(item.getBuyNum())));
        return vo;
    }
}
