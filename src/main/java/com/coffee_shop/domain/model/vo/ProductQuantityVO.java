package com.coffee_shop.domain.model.vo;

import java.util.Objects;

public class ProductQuantityVO {
    private final Integer value;

    public ProductQuantityVO(Integer value) {
        if(Objects.isNull(value) || value < 0)
            throw new RuntimeException("Product quantity with invalid value");
        this.value = value;
    }
    public Integer getValue() {
        return value;
    }

}
