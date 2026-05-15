package com.coffee_shop.domain.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String id) {
        super("Insufficient stock by product: " + id);
    }
}
