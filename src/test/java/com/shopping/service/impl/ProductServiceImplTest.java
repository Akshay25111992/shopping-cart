package com.shopping.service.impl;

import com.shopping.co.ProductRequestCO;
import com.shopping.dto.ProductResponseDTO;
import com.shopping.entity.Product;
import com.shopping.exception.ProductException;
import com.shopping.repository.ProductDaoImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductDaoImpl productDao;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void addProduct_shouldReturnId() {
        ProductRequestCO request = new ProductRequestCO();
        request.setName("cornflakes");

        Product saved = new Product();
        saved.setId("123");
        saved.setName("cornflakes");

        when(productDao.save(any(Product.class))).thenReturn(saved);

        String id = productService.addProduct(request);

        assertEquals("123", id);
        verify(productDao, times(1)).save(any(Product.class));
    }

    @Test
    void getProductByName_shouldReturnResponse() {
        Product product = new Product();
        product.setId("100");
        product.setName("cornflakes");

        when(productDao.findByNameLanguageAndCountryCode("cornflakes", "US"))
                .thenReturn(product);

        ProductResponseDTO result = productService.getProductByName("cornflakes", "US");

        assertEquals("100", result.getProduct().getId());
        verify(productDao, times(1)).findByNameLanguageAndCountryCode("cornflakes", "US");
    }

    @Test
    void getProductByName_shouldThrowNotFound_whenNull() {
        when(productDao.findByNameLanguageAndCountryCode("unknown", "US"))
                .thenReturn(null);

        ProductException ex = assertThrows(
                ProductException.class,
                () -> productService.getProductByName("unknown", "US")
        );

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, ex.getHttpStatus());
    }

    @Test
    void getProductByName_shouldThrowException_whenDaoFails() {
        when(productDao.findByNameLanguageAndCountryCode(anyString(), anyString()))
                .thenThrow(new RuntimeException("DB error"));

        ProductException ex = assertThrows(
                ProductException.class,
                () -> productService.getProductByName("cornflakes", "US")
        );

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, ex.getHttpStatus());
    }

}
