package com.shopping.service;

import com.shopping.co.ProductRequestCO;
import com.shopping.dto.ProductResponseDTO;

import java.io.IOException;
import java.util.List;

public interface ProductService {
    String addProduct(ProductRequestCO product);

    ProductResponseDTO getProductByName(String name, String country) throws IOException;

    List<ProductResponseDTO> getAllProducts(String country) throws IOException;
}
