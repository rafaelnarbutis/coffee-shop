package com.coffee_shop.config.handler;

import com.coffee_shop.domain.exception.InactiveProductsException;
import com.coffee_shop.domain.exception.InsufficientStockException;
import com.coffee_shop.domain.exception.ProductAlreadyExistsException;
import com.coffee_shop.domain.exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleProductAlreadyExists(
            ProductAlreadyExistsException ex
    ) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler({
            ProductNotFoundException.class,
            InsufficientStockException.class,
            InactiveProductsException.class,
            RuntimeException.class
    })
    public ResponseEntity<ErrorResponse> handleRuntimeException (
            RuntimeException  ex
    ) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage()));
    }

    public record ErrorResponse(String message) {
    }
}

