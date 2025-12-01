package com.shopping.service.impl;


import com.shopping.co.CartRequestCO;
import com.shopping.dto.CartResponseDTO;
import com.shopping.entity.Cart;
import com.shopping.exception.CartException;
import com.shopping.service.CartService;
import com.shopping.util.CalculationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
@ConditionalOnProperty(name = "is.stimulation.test.enabled", havingValue = "true", matchIfMissing = true)
public class CartServiceImplV2 implements CartService {

    private final Map<String, Cart> memoryStore = new ConcurrentHashMap<>();

    @Override
    public CartResponseDTO addToCart(CartRequestCO cartRequestCO) {

        try {

            Cart cart = new Cart();
            BeanUtils.copyProperties(cartRequestCO, cart);
            CalculationUtil.calculateSubTotal(cart);
            CalculationUtil.calculateTotalTax(cart);
            CalculationUtil.calculateTotalAmountIncludingTax(cart);
            // generate fake ID if needed
            cart.setId(cart.getId() != null ? cart.getId() : UUID.randomUUID().toString());

            // Save in-memory instead of Mongo
            memoryStore.put(cartRequestCO.getUserId(), cart);

            return new CartResponseDTO(cart);

        } catch (Exception ex) {
            throw new CartException(
                    "Failed to save cart in memory",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    ex
            );
        }
    }

    @Override
    public CartResponseDTO getActiveCart(String userId) {
        Cart cart = memoryStore.get(userId);

        if (cart == null) {
            throw new CartException("No active cart found for user", HttpStatus.NOT_FOUND, null);
        }

        return new CartResponseDTO(cart);
    }

}
