package com.coffee_shop.domain.service.product;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.exception.ProductNotFoundException;
import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.model.Product;
import com.coffee_shop.domain.service.UseCase;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class UpdateProduct implements UseCase<UpdateProduct.Input, Mono<Void>> {
    private final ProductRepositoryGateway productRepositoryGateway;

    public UpdateProduct(ProductRepositoryGateway productRepositoryGateway) {
        this.productRepositoryGateway = productRepositoryGateway;
    }

    @Override
    public Mono<Void> execute(Input input) {
        return productRepositoryGateway.findOneById(input.id)
                .flatMap(product -> {
                    if(product == null)
                        return Mono.error(new ProductNotFoundException(input.id));

                    final Product productUpdated = new Product(
                            product.getId(),
                            product.getName(),
                            input.price,
                            input.status,
                            input.quantity
                    );

                    return productRepositoryGateway.updatePartial(productUpdated);

                });
    }

    public record Input(UUID id, Double price, Status status, Integer quantity){}
}
