package com.coffee_shop.infra.adapters.out.datasource.repository;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.exception.InsufficientStockException;
import com.coffee_shop.domain.exception.ProductNotFoundException;
import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.model.Product;
import com.coffee_shop.infra.adapters.out.datasource.entities.ProductEntity;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.UUID;

@Service
public class ProductRepositoryGatewayImpl implements ProductRepositoryGateway {

    private static final String STOCK_SQL = """
            UPDATE product
            SET quantity = quantity - $1
            WHERE product_id = $2
            AND quantity >= $1
            """;

    private final ProductRepository productRepository;

    private final DatabaseClient databaseClient;

    public ProductRepositoryGatewayImpl(ProductRepository productRepository, DatabaseClient databaseClient) {
        this.productRepository = productRepository;
        this.databaseClient = databaseClient;
    }

    @Override
    public Mono<Product> findOneById(UUID uuid) {
        return productRepository.findById(uuid)
                .map(ProductEntity::toDomain)
                .switchIfEmpty(Mono.error(new ProductNotFoundException(uuid)));
    }

    @Override
    public Flux<Product> findAllByParams(Params params) {

        String status = params.status() == null ? null : Objects.toString(params.status());

        return productRepository.findByFilters(params.name(), status).map(ProductEntity::toDomain);

    }

    @Override
    public Mono<Void> create(Product product) {
        return productRepository.save(ProductEntity.create(product)).then();
    }

    @Override
    public Mono<Void> updatePartial(Product product) {
        return productRepository.save(ProductEntity.load(product)).then();
    }

    public Mono<Void> decrementStock(UUID productId, Integer quantity) {
        return databaseClient.sql(STOCK_SQL)
                .bind(0, quantity)
                .bind(1, productId)
                .fetch()
                .rowsUpdated()
                .flatMap(rows -> {
                    if (rows == 0) {
                        return Mono.error(new InsufficientStockException(productId.toString()));
                    }
                    return Mono.empty();
                });
    }
}
