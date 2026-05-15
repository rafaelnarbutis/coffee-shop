package com.coffee_shop.infra.adapters.out.datasource.repository;

import com.coffee_shop.infra.adapters.out.datasource.entities.ProductEntity;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public interface ProductRepository extends ReactiveCrudRepository<ProductEntity, UUID> {

    @Query("""
                SELECT *
                FROM product
                WHERE (:name IS NULL OR product_name ILIKE CONCAT('%', :name, '%'))
                    AND (:status IS NULL OR status = :status)
    """)
    Flux<ProductEntity> findByFilters(
            String name,
            String status
    );

    @Modifying
    @Query("""
             UPDATE product
                SET quantity = quantity - :quantity
                WHERE product_id = :productId
                AND quantity >= :quantity
            """)
    Mono<Void> decrementStock(UUID productId, Integer quantity);
}
