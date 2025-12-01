package com.shopping.co;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.shopping.entity.Cart;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class CartRequestCO extends BaseRequestCO {
    String id;
    @NotNull(message = "Items cannot be null")
    @NotEmpty(message = "Cart must contain at least one item")
    List<Cart.CartItems> items;
    @NotBlank(message = "User ID cannot be blank")
    String userId;

    @JsonIgnore
    BigDecimal subTotal;
    @JsonIgnore
    BigDecimal taxAmount;
    @JsonIgnore
    BigDecimal total;

}
