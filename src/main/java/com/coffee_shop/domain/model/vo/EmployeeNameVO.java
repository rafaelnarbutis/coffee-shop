package com.coffee_shop.domain.model.vo;

import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class EmployeeNameVO {
    private final String value;

    public EmployeeNameVO(String value) {
        if(Objects.isNull(value) || StringUtils.isBlank(value))
            throw new RuntimeException("Product id with invalid value");

        this.value = value;
    }
    public String getValue() {
        return value;
    }
}
