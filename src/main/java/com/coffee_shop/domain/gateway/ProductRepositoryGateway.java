package com.coffee_shop.domain.gateway;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;
import java.util.UUID;

public interface ProductRepositoryGateway {
    Mono<Product> findOneById(UUID uuid);
    Flux<Product> findAllByParams(Params params);
    Mono<Void> create(Product product);
    Mono<Void> updatePartial(Product product);
    record Params(Status status, String name) {}

    Mono<Void> decrementStock(UUID productId, Integer quantity);
}
