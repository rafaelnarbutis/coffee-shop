package com.coffee_shop.domain.model.vo;

import java.util.UUID;

public class PurchaseDetailVO {
    private final ProductIdVO productIdVO;
    private final ProductPriceVO price;
    private final ProductQuantityVO quantity;
    public PurchaseDetailVO(UUID productIdVO, Double price, Integer quantity) {
        this.productIdVO = new ProductIdVO(productIdVO);
        this.price = new ProductPriceVO(price);
        this.quantity = new ProductQuantityVO(quantity);
    }

    public final Double sum() {
        return price.getValue() * quantity.getValue();
    }

    @Override
    public int hashCode() {
        return productIdVO.hashCode();
    }
    public String getProductIdVO() {
        return productIdVO.getId().toString();
    }

    public Double getPrice() {
        return price.getValue();
    }

    public Integer getQuantity() {
        return quantity.getValue();
    }

}
