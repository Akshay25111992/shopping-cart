package com.shopping.service.impl;

import com.shopping.co.ProductRequestCO;
import com.shopping.dto.ProductResponseDTO;
import com.shopping.entity.Product;
import com.shopping.exception.ProductException;
import com.shopping.repository.ProductDaoImpl;
import com.shopping.service.ProductService;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@ConditionalOnProperty(name = "is.stimulation.test.enabled", havingValue = "false")
public class ProductServiceImpl implements ProductService {
    private final ProductDaoImpl productDao;

    public ProductServiceImpl(ProductDaoImpl productDao) {
        this.productDao = productDao;
    }

    @Override
    public String addProduct(ProductRequestCO product) {
        Product productEntity = new Product();
        BeanUtils.copyProperties(product, productEntity);
        return productDao.save(productEntity).getId();
    }

    @Override
    public ProductResponseDTO getProductByName(String name, String country) {

        try {
            Product product = productDao.findByNameLanguageAndCountryCode(name, country);

            if (product != null) {
                return new ProductResponseDTO(product);
            }
            throw new ProductException("Product not found", HttpStatus.NOT_FOUND, null);
        } catch (Exception e) {
            throw new ProductException("Failed to fetch/convert product", HttpStatus.INTERNAL_SERVER_ERROR, e);
        }
    }

    @Override
    public List<ProductResponseDTO> getAllProducts(String country) {
        // Logic to fetch all products
        return null;
    }
}
