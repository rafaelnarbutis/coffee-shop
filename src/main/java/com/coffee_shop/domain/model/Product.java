package com.coffee_shop.domain.model;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.model.vo.ProductIdVO;
import com.coffee_shop.domain.model.vo.ProductNameVO;
import com.coffee_shop.domain.model.vo.ProductPriceVO;
import com.coffee_shop.domain.model.vo.ProductQuantityVO;

import java.util.UUID;

public class Product {
    private final ProductIdVO id;
    private final ProductNameVO name;
    private final ProductPriceVO price;
    private final Status status;
    private final ProductQuantityVO quantity;

    public Product(UUID id, String name, Double price, Status status, Integer quantity) {
        this.id = new ProductIdVO(id);
        this.name = new ProductNameVO(name);
        this.price = new ProductPriceVO(price);
        this.status = status;
        this.quantity = new ProductQuantityVO(quantity);
    }

    public UUID getId() {
        return id.getId();
    }

    public String getName() {
        return name.getValue();
    }

    public Double getPrice() {
        return price.getValue();
    }

    public Status getStatus() {
        return status;
    }

    public Integer getQuantity() {
        return quantity.getValue();
    }
}
