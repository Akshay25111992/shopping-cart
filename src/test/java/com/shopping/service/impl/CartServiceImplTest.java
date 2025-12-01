package com.shopping.service.impl;

import com.shopping.co.CartRequestCO;
import com.shopping.dto.CartResponseDTO;
import com.shopping.entity.Cart;
import com.shopping.exception.CartException;
import com.shopping.repository.CartDaoImpl;
import com.shopping.util.CalculationUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CartServiceImplTest {

    @Mock
    private CartDaoImpl cartDaoImpl;

    @InjectMocks
    private CartServiceImpl cartService;

    private CartRequestCO request;
    private Cart savedCart;

    @BeforeEach
    void setup() {
        request = new CartRequestCO();
        request.setUserId("123");
        Cart.CartItems cartItem = new Cart.CartItems();
        cartItem.setProductName("cornflakes");
        cartItem.setQuantity(2);
        cartItem.setPricePerUnit(new BigDecimal("2.50"));
        request.setItems(java.util.List.of(cartItem));
        savedCart = new Cart();
        savedCart.setUserId("123");
        savedCart.setItems(java.util.List.of(cartItem));
    }

    @Test
    void addToCart_success() {
        when(cartDaoImpl.save(any(Cart.class))).thenReturn(savedCart);
        CartResponseDTO response = cartService.addToCart(request);
        assertEquals("123", response.getCart().getUserId());
        verify(cartDaoImpl, times(1)).save(any(Cart.class));
    }

    @Test
    void addToCart_save_throwsException() {
        when(cartDaoImpl.save(any(Cart.class))).thenThrow(new RuntimeException("DB error"));
        CartException ex = assertThrows(CartException.class, () -> cartService.addToCart(request));
        assertTrue(ex.getMessage().contains("Database error while saving cart"));
    }

    @Test
    void addToCart_calculation_throwsException() {
        when(cartDaoImpl.save(any(Cart.class))).thenReturn(savedCart);
        Mockito.mockStatic(CalculationUtil.class).when(() ->
                CalculationUtil.calculateSubTotal(any())
        ).thenThrow(new RuntimeException("Calc error"));

        CartException ex = assertThrows(CartException.class, () -> cartService.addToCart(request));
        assertTrue(ex.getMessage().contains("Failed to calculate cart totals"));
    }

    @Test
    void getActiveCart_success() {
        when(cartDaoImpl.findByUserId("123")).thenReturn(savedCart);
        CartResponseDTO response = cartService.getActiveCart("123");
        assertEquals("123", response.getCart().getUserId());
        verify(cartDaoImpl, times(1)).findByUserId("123");
    }

    @Test
    void getActiveCart_notFound() {
        when(cartDaoImpl.findByUserId("123")).thenReturn(null);
        CartException ex = assertThrows(CartException.class, () -> cartService.getActiveCart("123"));
        assertTrue(ex.getMessage().contains("No active cart found"));
    }

    @Test
    void getActiveCart_dbException() {
        when(cartDaoImpl.findByUserId("123")).thenThrow(new RuntimeException("DB error"));
        CartException ex = assertThrows(CartException.class, () -> cartService.getActiveCart("123"));
        assertTrue(ex.getMessage().contains("Database error while fetching cart"));
    }
}
