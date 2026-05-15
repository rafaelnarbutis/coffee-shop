package com.coffee_shop.domain.service.purchase;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.exception.InactiveProductsException;
import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.gateway.PurchaseRepositoryGateway;
import com.coffee_shop.domain.model.Product;
import com.coffee_shop.domain.model.Purchase;
import com.coffee_shop.domain.service.UseCase;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
        final Map<UUID, Product> productsById = new LinkedHashMap<>();

        return Flux.fromIterable(input.productDetails())
                .concatMap(productDetail -> productRepositoryGateway
                        .findOneById(productDetail.productId)
                        .doOnNext(product -> productsById.put(product.getId(), product))
                        .filter(product -> product.getStatus() != Status.ACTIVE)
                        .map(Product::getId))
                .distinct()
                .collectList()
                .flatMap(inactiveProductIds -> {
                    if (!inactiveProductIds.isEmpty()) {
                        return Mono.error(new InactiveProductsException(inactiveProductIds));
                    }

                    input.productDetails().forEach(productDetail -> purchase.addProduct(
                            productsById.get(productDetail.productId),
                            productDetail.quantity
                    ));

                    return purchaseRepositoryGateway.create(purchase);
                });
    }

    public record Input(String employeeName, List<ProductDetail> productDetails) {}
    public record ProductDetail(UUID productId, Integer quantity){}
}
