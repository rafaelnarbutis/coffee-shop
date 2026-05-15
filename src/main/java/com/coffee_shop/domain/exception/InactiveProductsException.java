package com.coffee_shop.domain.exception;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class InactiveProductsException extends RuntimeException {
    public InactiveProductsException(List<UUID> ids) {
        super("Products with ids " + ids.stream()
                .map(UUID::toString)
                .collect(Collectors.joining(", ")) + " are inactive");
    }
}
