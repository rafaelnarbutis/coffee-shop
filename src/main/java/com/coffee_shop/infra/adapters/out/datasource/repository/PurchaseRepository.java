package com.coffee_shop.infra.adapters.out.datasource.repository;

import com.coffee_shop.infra.adapters.out.datasource.entities.PurchaseEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PurchaseRepository extends ReactiveCrudRepository<PurchaseEntity, UUID> {
}
