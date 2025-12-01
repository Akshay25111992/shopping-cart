package com.shopping.entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;


@Document(value = "product")
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper=false)
public class Product extends BaseEntity {

    String name;

    String description;

    List<Price> price;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Price {
        BigDecimal amount;
        String currency;
        String countryCode;

    }

    public Product(String name, String description, List<Price> price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }
}


