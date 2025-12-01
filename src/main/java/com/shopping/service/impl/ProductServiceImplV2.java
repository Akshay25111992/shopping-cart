package com.shopping.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.shopping.co.ProductRequestCO;
import com.shopping.dto.ProductResponseDTO;
import com.shopping.entity.Product;
import com.shopping.service.ProductService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@ConditionalOnProperty(name = "is.stimulation.test.enabled", havingValue = "true", matchIfMissing = true)
public class ProductServiceImplV2 implements ProductService {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private List<Product> testData;

    @Override
    public String addProduct(ProductRequestCO product) {
        return null;
    }

    @Override
    public ProductResponseDTO getProductByName(String name, String country) throws IOException {
        testData = loadProducts();
        return testData.stream()
                .filter(p -> name == null || p.getName().equalsIgnoreCase(name))
                .filter(p -> country == null || p.getPrice().stream()
                        .anyMatch(price -> price.getCountryCode().equalsIgnoreCase(country)))
                .findFirst()
                .map(raw -> {
                    ProductResponseDTO dto = new ProductResponseDTO();
                    dto.setProduct(raw);
                    return dto;
                })
                .orElse(null);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts(String country) throws IOException {
        testData = loadProducts();
        return testData.stream()
                .filter(p -> country == null || p.getPrice().stream()
                        .anyMatch(price -> price.getCountryCode().equalsIgnoreCase(country)))
                .map(raw -> {
                    ProductResponseDTO dto = new ProductResponseDTO();
                    dto.setProduct(raw);
                    return dto;
                })
                .collect(Collectors.toList());

    }

    public List<Product> loadProducts() throws IOException {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream is = ProductServiceImplV2.class
                    .getClassLoader()
                    .getResourceAsStream("test-data/product.json");

            List<Product> raw = mapper.readValue(
                    is,
                    new TypeReference<List<Product>>() {
                    }
            );

            return raw.stream()
                    .map(this::convertToProduct)
                    .toList();

        } catch (Exception e) {
            throw new RuntimeException("Failed to load test JSON", e);
        }
    }

    private Product convertToProduct(Product raw) {
        String name = raw.getName();
        String description = raw.getDescription();
        List<Product.Price> convertedPrices = raw.getPrice().stream()
                .map(p -> new Product.Price(p.getAmount(), p.getCurrency(), p.getCountryCode()))
                .toList();

        return new Product(
                name,
                description,
                convertedPrices
        );
    }
}
