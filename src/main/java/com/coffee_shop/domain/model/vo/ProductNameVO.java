package com.coffee_shop.domain.model.vo;

import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class ProductNameVO {
    private final String value;

    public ProductNameVO(String value) {
        if(Objects.isNull(value) || StringUtils.isBlank(value))
            throw new RuntimeException("Product name with invalid value");
        this.value = value;
    }
    public String getValue() {
        return value;
    }
}
