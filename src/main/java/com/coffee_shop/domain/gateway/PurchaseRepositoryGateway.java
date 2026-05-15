package com.coffee_shop.domain.gateway;

import com.coffee_shop.domain.model.Purchase;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface PurchaseRepositoryGateway {
    Mono<Purchase> findOneById(UUID uuid);
    Flux<Purchase> findAllByParams();
    Mono<Void> create(Purchase purchase);
}
