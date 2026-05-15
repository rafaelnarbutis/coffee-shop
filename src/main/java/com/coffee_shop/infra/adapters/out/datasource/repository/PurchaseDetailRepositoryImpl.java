package com.coffee_shop.infra.adapters.out.datasource.repository;

import com.coffee_shop.infra.adapters.out.datasource.entities.PurchaseDetailEntity;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;


@Service
public class PurchaseDetailRepositoryImpl implements PurchaseDetailRepository {
    private static final String SQL = """
                INSERT INTO purchase_detail (
                    purchase_id,
                    product_id,
                    quantity
                ) VALUES (
                    $1,
                    $2,
                    $3
                )
                """;
    private final DatabaseClient databaseClient;

    public PurchaseDetailRepositoryImpl(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
    }

    @Override
    public Mono<Void> create(PurchaseDetailEntity purchaseDetailEntity) {
        return databaseClient.sql(SQL)
                .bind(0, UUID.fromString(purchaseDetailEntity.getPurchaseId()))
                .bind(1, UUID.fromString(purchaseDetailEntity.getProductId()))
                .bind(2, purchaseDetailEntity.getQuantity())
                .fetch()
                .rowsUpdated()
                .then();
    }
}
