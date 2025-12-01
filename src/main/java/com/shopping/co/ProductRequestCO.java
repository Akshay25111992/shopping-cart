package com.shopping.co;

import com.shopping.entity.BaseEntity;
import com.shopping.entity.Product;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@EqualsAndHashCode(callSuper = false)
public class ProductRequestCO extends BaseRequestCO {

    String id;
    @NotBlank(message = "Product name cannot be blank")
    String name;
    @NotBlank(message = "Product description cannot be blank")
    String description;
    @NotBlank(message = "Product category cannot be blank")
    List<Product.Price> price;

}
