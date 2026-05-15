package com.coffee_shop.domain.service.product;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.model.Product;
import com.coffee_shop.domain.service.UseCase;
import reactor.core.publisher.Flux;

import java.util.UUID;

public class FindAllProducts implements UseCase<FindAllProducts.Input, Flux<FindAllProducts.Output>> {
    private final ProductRepositoryGateway productRepositoryGateway;
    public FindAllProducts(ProductRepositoryGateway productRepositoryGateway) {
        this.productRepositoryGateway = productRepositoryGateway;
    }
    @Override
    public Flux<Output> execute(Input input) {
        final Flux<Product> products = productRepositoryGateway.findAllByParams(
                new ProductRepositoryGateway.Params(
                        input.status,
                        input.name
                )
        );

        return products
                .map(product -> new Output(
                        product.getId(),
                        product.getName(),
                        product.getPrice(),
                        product.getStatus().toString(),
                        product.getQuantity()
                        )
                );
    }


    public record Input(Status status, String name){}
    public record Output(UUID id, String name, Double price, String status, Integer quantity){}
}
