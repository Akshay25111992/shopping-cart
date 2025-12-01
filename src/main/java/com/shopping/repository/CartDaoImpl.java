package com.shopping.repository;

import com.shopping.dto.CartResponseDTO;
import com.shopping.entity.Cart;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface CartDaoImpl extends MongoRepository<Cart, Long> {

    @Query("{ 'userId': ?0 }")
    Cart findByUserId(String userId);
}
