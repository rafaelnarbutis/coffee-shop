package com.coffee_shop.infra.adapters.out.datasource.entities;

import com.coffee_shop.domain.model.Purchase;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.UUID;

@Table("purchase")
public class PurchaseEntity implements Persistable<UUID> {

    @Id
    @Column("purchase_id")
    private UUID purchaseId;

    @Column("employee_name")
    private String employeeName;

    @Column("purchase_date_time")
    private LocalDateTime purchaseDateTime;

    @Column("total")
    private Double total;

    @Transient
    private boolean isNew;

    public PurchaseEntity(UUID purchaseId, String employeeName, LocalDateTime purchaseDateTime, Double total) {
        this.purchaseId = purchaseId;
        this.employeeName = employeeName;
        this.purchaseDateTime = purchaseDateTime;
        this.total = total;
    }

    public Purchase toDomain() {
        return Purchase.restore(this.purchaseId,
                this.employeeName,
                HashSet.newHashSet(0),
                this.purchaseDateTime
        );
    }

    public static final PurchaseEntity create(Purchase purchase) {
        final PurchaseEntity purchaseEntity = new PurchaseEntity(
                purchase.getPurchaseIdVO(),
                purchase.getEmployeeName(),
                purchase.getLocalDateTime(),
                purchase.getTotal());

        purchaseEntity.isNew = true;

        return purchaseEntity;
    }

    public UUID getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(UUID purchaseId) {
        this.purchaseId = purchaseId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public LocalDateTime getPurchaseDateTime() {
        return purchaseDateTime;
    }

    public void setPurchaseDateTime(LocalDateTime purchaseDateTime) {
        this.purchaseDateTime = purchaseDateTime;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public @Nullable UUID getId() {
        return this.purchaseId;
    }

    @Override
    public boolean isNew() {
        return this.isNew;
    }
}