package com.shopping.exception;

import com.shopping.dto.ErrorResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Collections;


@ControllerAdvice
@Slf4j
public class ExceptionAdvice {

    @ExceptionHandler(CartException.class)
    public ResponseEntity<ErrorResponseDTO> handleCartException(CartException ex) {
        log.error("Unexpected error occurred", ex);

        return new ResponseEntity<>(createErrorResponse(ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ProductException.class)
    public ResponseEntity<ErrorResponseDTO> handleProductException(CartException ex) {
        log.error("Unexpected error occurred", ex);

        return new ResponseEntity<>(createErrorResponse(ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGenericException(Exception ex) {
        log.error("Unexpected error occurred", ex);

        return new ResponseEntity<>(createErrorResponse(ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);

    }

    private ErrorResponseDTO createErrorResponse(String errorMessage) {
        return ErrorResponseDTO.builder()
                .status(false)
                .message(errorMessage)
                .data(Collections.emptyMap())
                .build();
    }
}
