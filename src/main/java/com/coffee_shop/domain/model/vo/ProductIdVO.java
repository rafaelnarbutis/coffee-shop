package com.coffee_shop.domain.model.vo;


import java.util.Objects;
import java.util.UUID;

public class ProductIdVO {
    private final UUID id;
    public ProductIdVO(UUID id) {
        if(Objects.isNull(id))
            throw new RuntimeException("Product id with invalid value");
        this.id = id;
    }
    public UUID getId() {
        return id;
    }
}
