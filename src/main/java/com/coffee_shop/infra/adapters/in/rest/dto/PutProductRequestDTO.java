package com.coffee_shop.infra.adapters.in.rest.dto;

import com.coffee_shop.domain.enums.Status;

public record PutProductRequestDTO(Double price, Status status, Integer quantity) { }
