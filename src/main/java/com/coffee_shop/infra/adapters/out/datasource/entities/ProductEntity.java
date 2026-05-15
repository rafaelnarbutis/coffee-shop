package com.coffee_shop.infra.adapters.out.datasource.entities;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.model.Product;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("product") // Define a tabela no banco de dados
public class ProductEntity implements Persistable<UUID> {

    @Id
    @Column("product_id")
    private UUID productId;

    @Column("product_name")
    private String productName;

    @Column("price")
    private Double price;

    @Column("status")
    private String status;

    @Column("quantity")
    private Integer quantity;

    @Transient
    private boolean isNew = false;

    public ProductEntity(UUID productId, String productName, Double price, String status, Integer quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.status = status;
        this.quantity = quantity;}

    public final Product toDomain() {
        return new Product(productId, productName, price, Status.valueOf(status), quantity);
    }

    public static final ProductEntity load(Product product) {
        final ProductEntity productEntity =  new ProductEntity(product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStatus().toString(),
                product.getQuantity()
        );

        productEntity.isNew = false;

        return  productEntity;
    }

    public static final ProductEntity create(Product product) {
        final ProductEntity productEntity = new ProductEntity(product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStatus().toString(),
                product.getQuantity()
        );

        productEntity.isNew = true;

        return productEntity;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public @Nullable UUID getId() {
        return this.getProductId();
    }

    @Override
    public boolean isNew() {
        return isNew;
    }
}