package com.coffee_shop.domain.model.vo;

import java.util.Objects;

public class ProductPriceVO {
    private final Double value;

    public ProductPriceVO(Double value) {
        if(Objects.isNull(value) || value < 0)
            throw new RuntimeException("Product price with invalid value");
        this.value = value;
    }

    public Double getValue() {
        return value;
    }
}
