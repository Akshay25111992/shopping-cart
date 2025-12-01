package com.shopping.controller;

import com.shopping.co.CartRequestCO;
import com.shopping.dto.ApiResponse;
import com.shopping.service.CartService;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@Validated
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add/items")
    public ApiResponse<Object> addItemsToCart(@Valid @RequestBody CartRequestCO cartRequestCO, BindingResult bindingResult) {
        return new ApiResponse<>(cartService.addToCart(cartRequestCO));
    }

    @GetMapping("/active/{userId}")
    public ApiResponse<Object> getActiveCart(@PathVariable("userId") String userId) {
        return new ApiResponse<>( cartService.getActiveCart(userId));
    }


}
