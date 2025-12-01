package com.shopping.service;

import com.shopping.co.CartRequestCO;
import com.shopping.dto.CartResponseDTO;

public interface CartService {

    CartResponseDTO addToCart(CartRequestCO cartRequestCO);
    CartResponseDTO getActiveCart(String userId);
}
