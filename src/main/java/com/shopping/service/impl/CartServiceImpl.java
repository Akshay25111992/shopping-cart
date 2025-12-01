package com.shopping.service.impl;

import com.shopping.co.CartRequestCO;
import com.shopping.dto.CartResponseDTO;
import com.shopping.entity.Cart;
import com.shopping.exception.CartException;
import com.shopping.repository.CartDaoImpl;
import com.shopping.service.CartService;
import com.shopping.util.CalculationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


@Service
@ConditionalOnProperty(name = "is.stimulation.test.enabled", havingValue = "false")
public class CartServiceImpl implements CartService {


    private final CartDaoImpl cartDaoImpl;

    public CartServiceImpl(CartDaoImpl cartDaoImpl) {
        this.cartDaoImpl = cartDaoImpl;
    }

    @Override
    public CartResponseDTO addToCart(CartRequestCO cartRequestCO) {

        Cart cart = new Cart();
        BeanUtils.copyProperties(cartRequestCO, cart);
        Cart cartResponse = null;
        try {
            cartResponse = cartDaoImpl.save(cart);

        } catch (Exception ex) {
            throw new CartException(
                    "Database error while saving cart for userId: " + cartRequestCO.getUserId(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    ex
            );
        }
        if (cartResponse != null) {
            try {
                CalculationUtil.calculateSubTotal(cartResponse);
                CalculationUtil.calculateTotalTax(cartResponse);
                CalculationUtil.calculateTotalAmountIncludingTax(cartResponse);
            } catch (Exception ex) {
                throw new CartException(
                        "Failed to calculate cart totals: " + ex.getMessage(),
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        ex
                );
            }
            return new CartResponseDTO(cartResponse);
        }

        throw new CartException("Failed to add/ update cart for user id" + cartRequestCO.getUserId() + " and cart id: " + cartRequestCO.getId(), HttpStatus.BAD_REQUEST, null);
    }

    @Override
    public CartResponseDTO getActiveCart(String userId) {
        Cart cartResponse = null;
        try {
            cartResponse = cartDaoImpl.findByUserId(userId);
        } catch (Exception ex) {
            throw new CartException(
                    "Database error while fetching cart for userId: " + userId,
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    ex
            );
        }
        if (cartResponse == null) {
            throw new CartException("No active cart found for user: " + userId, HttpStatus.NOT_FOUND, null);
        }
        return new CartResponseDTO(cartResponse);
    }
}
