package com.shopping.util;

import com.shopping.co.CartRequestCO;
import com.shopping.entity.Cart;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculationUtil {

    static final BigDecimal TAX_PERCENTAGE = new BigDecimal("12.5");


    public static void calculateSubTotal(Cart cart) {
        cart.setSubTotal(cart.getItems().stream()
                .map(item -> item.getPricePerUnit()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add).setScale(2, RoundingMode.HALF_UP));
    }

    public static void calculateTotalTax(Cart cart) {
        cart.setTaxAmount(cart.getSubTotal()
                .multiply(TAX_PERCENTAGE)
                .divide(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP)
        );
    }

    public static void calculateTotalAmountIncludingTax(Cart cart) {
        cart.setTotal(cart.getSubTotal().add(cart.getTaxAmount()).setScale(2, RoundingMode.CEILING));
    }
}
