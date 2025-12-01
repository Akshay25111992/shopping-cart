package com.shopping.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ProductException extends RuntimeException {

    private final HttpStatus httpStatus;

    public ProductException(String message, HttpStatus httpStatus, Exception ex) {
        super(message, ex);
        this.httpStatus = httpStatus;
    }
}
