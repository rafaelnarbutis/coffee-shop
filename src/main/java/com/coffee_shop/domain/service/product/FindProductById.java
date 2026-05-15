package com.coffee_shop.domain.service.product;

import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.service.UseCase;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class FindProductById implements UseCase<FindProductById.Input, Mono<FindProductById.Output>> {

    private final ProductRepositoryGateway productRepositoryGateway;

    public FindProductById(ProductRepositoryGateway productRepositoryGateway) {
        this.productRepositoryGateway = productRepositoryGateway;
    }

    @Override
    public Mono<Output> execute(Input input) {
        return productRepositoryGateway.findOneById(input.uuid)
                .flatMap(product -> Mono.just(new Output(product.getId(),
                        product.getName(),
                        product.getPrice(),
                        product.getStatus().toString(),
                        product.getQuantity()
                )));
    }

    public record Input(UUID uuid) {}
    public record Output(UUID id, String name, Double price, String status, Integer quantity){};
}
