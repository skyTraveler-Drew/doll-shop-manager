package com.dollshop.dollshopmanager.controller;

import com.dollshop.dollshopmanager.common.Result;
import com.dollshop.dollshopmanager.dto.request.CartAddDto;
import com.dollshop.dollshopmanager.dto.request.CartUpdateDto;
import com.dollshop.dollshopmanager.dto.response.CartItemVo;
import com.dollshop.dollshopmanager.service.CartItemService;
import com.dollshop.dollshopmanager.util.SessionUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cart-items")
@Tag(name = "购物车接口")
public class CartItemController {

    private final CartItemService cartItemService;

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @GetMapping
    @Operation(summary = "我的购物车")
    public Result<List<CartItemVo>> list(HttpSession session) {
        Long userId = SessionUtil.getUserId(session);
        return Result.success(cartItemService.listCartItems(userId));
    }

    @PostMapping
    @Operation(summary = "加入购物车")
    public Result<Void> add(@RequestBody CartAddDto dto, HttpSession session) {
        Long userId = SessionUtil.getUserId(session);
        cartItemService.addCartItem(userId, dto);
        return Result.success();
    }

    @PutMapping("/{id}")
    @Operation(summary = "修改购物车数量")
    public Result<Void> update(@PathVariable Long id, @RequestBody CartUpdateDto dto, HttpSession session) {
        Long userId = SessionUtil.getUserId(session);
        cartItemService.updateCartItem(userId, id, dto);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "移除购物车项")
    public Result<Void> delete(@PathVariable Long id, HttpSession session) {
        Long userId = SessionUtil.getUserId(session);
        cartItemService.removeCartItem(userId, id);
        return Result.success();
    }
}
