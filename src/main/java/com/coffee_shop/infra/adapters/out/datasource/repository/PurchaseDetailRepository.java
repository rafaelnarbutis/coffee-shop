package com.coffee_shop.infra.adapters.out.datasource.repository;

import com.coffee_shop.infra.adapters.out.datasource.entities.PurchaseDetailEntity;
import reactor.core.publisher.Mono;

public interface PurchaseDetailRepository {
    Mono<Void> create(PurchaseDetailEntity purchaseDetailEntity);
}
