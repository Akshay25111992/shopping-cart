package com.shopping.entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;


@Document(value = "cart")
@Data
@EqualsAndHashCode(callSuper=false)
public class Cart extends BaseEntity{

    List<CartItems> items;

    String userId;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CartItems {

        String productName;

        int quantity;

        BigDecimal pricePerUnit;

    }

    BigDecimal subTotal;

    BigDecimal taxAmount;

    BigDecimal total;


}
