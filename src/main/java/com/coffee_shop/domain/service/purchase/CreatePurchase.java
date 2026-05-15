package com.coffee_shop.domain.service.purchase;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.exception.ProductAlreadyExistsException;
import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.gateway.PurchaseRepositoryGateway;
import com.coffee_shop.domain.model.Product;
import com.coffee_shop.domain.model.Purchase;
import com.coffee_shop.domain.service.UseCase;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

public class CreatePurchase implements UseCase<CreatePurchase.Input, Mono<Void>> {
    private final PurchaseRepositoryGateway purchaseRepositoryGateway;
    private final ProductRepositoryGateway productRepositoryGateway;

    public CreatePurchase(PurchaseRepositoryGateway purchaseRepositoryGateway, ProductRepositoryGateway productRepositoryGateway) {
        this.purchaseRepositoryGateway = purchaseRepositoryGateway;
        this.productRepositoryGateway = productRepositoryGateway;
    }

    @Override
    public Mono<Void> execute(Input input) {
        final Purchase purchase = Purchase.create(input.employeeName);

        return Flux.fromIterable(input.productDetails())
                        .flatMap(productDetail ->
                                productRepositoryGateway
                                        .findOneById(productDetail.productId)
                                        .doOnNext(product -> purchase.addProduct(product, productDetail.quantity))
                        ).then(Mono.defer(() -> purchaseRepositoryGateway.create(purchase)));
    }

    public record Input(String employeeName, List<ProductDetail> productDetails) {}
    public record ProductDetail(UUID productId, Integer quantity){}
}
