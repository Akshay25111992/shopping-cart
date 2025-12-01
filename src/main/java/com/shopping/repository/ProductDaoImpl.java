package com.shopping.repository;

import com.shopping.entity.Product;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface ProductDaoImpl extends MongoRepository<Product, Long> {
    @Query("{ 'name': ?0, 'price.countryCode': ?1 }")
    Product findByNameLanguageAndCountryCode(String productName, String countryCode);

}
