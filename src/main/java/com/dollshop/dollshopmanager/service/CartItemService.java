package com.dollshop.dollshopmanager.service;

import com.baomidou.mybatisplus.extension.repository.IRepository;
import com.dollshop.dollshopmanager.dto.request.CartAddDto;
import com.dollshop.dollshopmanager.dto.request.CartUpdateDto;
import com.dollshop.dollshopmanager.dto.response.CartItemVo;
import com.dollshop.dollshopmanager.entity.CartItem;

import java.util.List;

public interface CartItemService extends IRepository<CartItem> {

    /**
     * 我的购物车列表
     */
    List<CartItemVo> listCartItems(Long userId);

    /**
     * 加入购物车（同商品累加数量）
     */
    void addCartItem(Long userId, CartAddDto dto);

    /**
     * 修改购物车项数量
     */
    void updateCartItem(Long userId, Long itemId, CartUpdateDto dto);

    /**
     * 移除购物车项
     */
    void removeCartItem(Long userId, Long itemId);
}
