package com.coffee_shop.domain.service.product;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.exception.ProductAlreadyExistsException;
import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.model.Product;
import com.coffee_shop.domain.service.UseCase;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class CreateProduct implements UseCase<CreateProduct.Input, Mono<Void>> {
    private final ProductRepositoryGateway productRepositoryGateway;

    public CreateProduct(ProductRepositoryGateway productRepositoryGateway) {
        this.productRepositoryGateway = productRepositoryGateway;
    }

    @Override
    public Mono<Void> execute(Input input) {
        return productRepositoryGateway.findAllByParams(new ProductRepositoryGateway.Params(null, input.name))
                .filter(product -> product.getName().equalsIgnoreCase(input.name))
                .hasElements()
                .flatMap(exist -> {
                    if (exist)
                        return Mono.error(new ProductAlreadyExistsException(input.name));

                    return productRepositoryGateway.create(
                            new Product(
                                    UUID.randomUUID(),
                                    input.name,
                                    input.price,
                                    Status.INACTIVATED,
                                    input.quantity
                            )
                    );
                });
    }

    public record Input(String name, Double price, Integer quantity) {}
}
