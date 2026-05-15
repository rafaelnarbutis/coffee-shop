package com.coffee_shop.infra.adapters.out.datasource.repository;

import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.gateway.PurchaseRepositoryGateway;
import com.coffee_shop.domain.model.Purchase;
import com.coffee_shop.infra.adapters.out.datasource.entities.PurchaseDetailEntity;
import com.coffee_shop.infra.adapters.out.datasource.entities.PurchaseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class PurchaseRepositoryGatewayImpl implements PurchaseRepositoryGateway {

    private final PurchaseRepository purchaseRepository;
    private final PurchaseDetailRepository purchaseDetailRepository;
    private final TransactionalOperator transactionalOperator;

    private final ProductRepositoryGateway productRepositoryGateway;

    public PurchaseRepositoryGatewayImpl(PurchaseRepository purchaseRepository, PurchaseDetailRepository purchaseDetailRepository, TransactionalOperator transactionalOperator, ProductRepositoryGateway productRepositoryGateway) {
        this.purchaseRepository = purchaseRepository;
        this.purchaseDetailRepository = purchaseDetailRepository;
        this.transactionalOperator = transactionalOperator;
        this.productRepositoryGateway = productRepositoryGateway;
    }

    @Override
    public Mono<Purchase> findOneById(UUID uuid) {
        return purchaseRepository.findById(uuid)
                .map(PurchaseEntity::toDomain)
                .switchIfEmpty(Mono.error(new RuntimeException("Purchase not found")));
    }

    @Override
    public Flux<Purchase> findAllByParams() {
        return purchaseRepository.findAll().map(PurchaseEntity::toDomain);
    }

    @Override
    public Mono<Void> create(Purchase purchase) {
        Mono<Void> transaction =  purchaseRepository.save(PurchaseEntity.create(purchase))
                .thenMany(
                        Flux.fromIterable(purchase.getPurchaseDetailVOS())
                                .concatMap(purchaseDetailVO ->
                                        purchaseDetailRepository.create(
                                                PurchaseDetailEntity.load(
                                                        purchase.getPurchaseIdVO(),
                                                        purchaseDetailVO
                                                )
                                        ).then(productRepositoryGateway.decrementStock(
                                                UUID.fromString(purchaseDetailVO.getProductIdVO()),
                                                purchaseDetailVO.getQuantity()
                                        ))
                                )
                ).then();

        return transactionalOperator.transactional(transaction);
    }
}
