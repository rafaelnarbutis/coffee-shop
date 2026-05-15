package com.coffee_shop.infra.adapters.in.rest.dto;

import java.util.List;
import java.util.UUID;

public record PostPurchaseRequestDTO(String employeeName, List<PostPurchaseDetailRequestDTO>  details) {
    public record PostPurchaseDetailRequestDTO(UUID productId, Integer quantity) {}
}

