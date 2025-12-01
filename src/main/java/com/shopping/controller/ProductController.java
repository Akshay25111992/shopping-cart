package com.shopping.controller;

import com.shopping.co.ProductRequestCO;
import com.shopping.dto.ApiResponse;
import com.shopping.dto.ProductResponseDTO;
import com.shopping.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/product")
@Validated
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @PostMapping("/add")
    public ApiResponse<Object> addProduct(@RequestHeader(value = "local") String local, @Valid @RequestBody ProductRequestCO productCO, final BindingResult bindingResult) {
        return new ApiResponse<>(Map.of("productId", productService.addProduct(productCO)));
    }

    @GetMapping("/name/{name}")
    public ApiResponse<Object> getProductByName(@PathVariable("name") String name, @RequestHeader(value = "country-code", required = false, defaultValue = "US") String country, @RequestHeader(value = "local") String local) throws IOException {
        return new ApiResponse<>(productService.getProductByName(name, country));
    }

    @GetMapping("/all")
    public ApiResponse<List<ProductResponseDTO>> getProductList(@RequestHeader(value = "country-code", required = false, defaultValue = "US") String country, @RequestHeader(value = "local") String local) throws IOException {
        return new ApiResponse<>(productService.getAllProducts(country));
    }
}
