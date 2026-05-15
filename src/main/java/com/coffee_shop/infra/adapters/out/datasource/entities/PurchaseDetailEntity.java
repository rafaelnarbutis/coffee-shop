package com.coffee_shop.infra.adapters.out.datasource.entities;

import com.coffee_shop.domain.model.vo.PurchaseDetailVO;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("purchase_detail")
public class PurchaseDetailEntity {

    @Column("purchase_id")
    private String purchaseId;

    @Column("product_id")
    private String productId;

    @Column("quantity")
    private Integer quantity;

    public PurchaseDetailEntity(String purchaseId, String productId, Integer quantity) {
        this.purchaseId = purchaseId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public static PurchaseDetailEntity load(UUID purchaseId, PurchaseDetailVO purchaseDetailVO) {
        return new PurchaseDetailEntity(
                purchaseId.toString(),
                purchaseDetailVO.getProductIdVO(),
                purchaseDetailVO.getQuantity()
        );
    }

    public String getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(String purchaseId) {
        this.purchaseId = purchaseId;
    }

    public String getProductId() {
        return this.productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}