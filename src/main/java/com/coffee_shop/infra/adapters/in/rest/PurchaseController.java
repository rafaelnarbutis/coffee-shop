package com.coffee_shop.infra.adapters.in.rest;

import com.coffee_shop.domain.service.UseCase;
import com.coffee_shop.domain.service.product.CreateProduct;
import com.coffee_shop.domain.service.purchase.CreatePurchase;
import com.coffee_shop.infra.adapters.in.rest.dto.PostPurchaseRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {

    private final UseCase<CreatePurchase.Input, Mono<Void>> createPurchaseUseCase;

    public PurchaseController(UseCase<CreatePurchase.Input, Mono<Void>> createPurchaseUseCase) {
        this.createPurchaseUseCase = createPurchaseUseCase;
    }
    @PostMapping
    public Mono<Void> postPurchase(@RequestBody PostPurchaseRequestDTO postPurchaseRequestDTO) {
        return createPurchaseUseCase.execute(new CreatePurchase.Input(
                postPurchaseRequestDTO.employeeName(),
                postPurchaseRequestDTO.details()
                        .stream()
                        .map(request -> new CreatePurchase.ProductDetail(
                                request.productId(),
                                request.quantity())
                        ).collect(Collectors.toList()))
        );
    }
}
