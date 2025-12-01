package com.shopping.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class CartException extends RuntimeException {

    private final HttpStatus httpStatus;

    public CartException(String message, HttpStatus httpStatus, Exception e) {
        super(message, e);
        this.httpStatus = httpStatus;
    }


}
