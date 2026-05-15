package com.coffee_shop.infra.adapters.in.rest;

import com.coffee_shop.domain.enums.Status;
import com.coffee_shop.domain.service.*;
import com.coffee_shop.domain.service.product.CreateProduct;
import com.coffee_shop.domain.service.product.FindAllProducts;
import com.coffee_shop.domain.service.product.FindProductById;
import com.coffee_shop.domain.service.product.UpdateProduct;
import com.coffee_shop.infra.adapters.in.rest.dto.PostProductRequestDTO;
import com.coffee_shop.infra.adapters.in.rest.dto.PutProductRequestDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final UseCase<CreateProduct.Input, Mono<Void>> createProductUseCase;
    private final UseCase<FindAllProducts.Input, Flux<FindAllProducts.Output>> findAllProductsUseCase;
    private final UseCase<FindProductById.Input, Mono<FindProductById.Output>> findProductByIdUseCase;
    private final UseCase<UpdateProduct.Input, Mono<Void>> updatePartialProduct;
    public ProductController(
            UseCase<CreateProduct.Input, Mono<Void>> createProductUseCase, UseCase<FindAllProducts.Input, Flux<FindAllProducts.Output>> findAllProductsUseCase, FindAllProducts findAllProducts, UseCase<FindProductById.Input, Mono<FindProductById.Output>> findProductByIdUseCase, UseCase<UpdateProduct.Input, Mono<Void>> updatePartialProduct) {
        this.createProductUseCase = createProductUseCase;
        this.findAllProductsUseCase = findAllProductsUseCase;
        this.findProductByIdUseCase = findProductByIdUseCase;
        this.updatePartialProduct = updatePartialProduct;
    }

    @GetMapping("/{id}")
    public final Mono<?> getProduct(@PathVariable("id") UUID productId) {
        return findProductByIdUseCase.execute(new FindProductById.Input(productId));
    }

    @GetMapping
    public final Flux<?> getProduct(@RequestParam(name = "status", required = false) Status status,
                                    @RequestParam(name = "name", required = false) String name) {
        return findAllProductsUseCase.execute(new FindAllProducts.Input(status, name));
    }

    @PostMapping
    public final Mono<Void> postProduct(@RequestBody PostProductRequestDTO postProductRequestDTO) {
        return createProductUseCase.execute(new CreateProduct.Input(
                postProductRequestDTO.name(),
                postProductRequestDTO.price(),
                postProductRequestDTO.quantity()
                )
        );
    }

    @PatchMapping("/{id}")
    public final Mono<Void> patchProduct(@PathVariable("id") UUID productId, @RequestBody PutProductRequestDTO putProductRequestDTO) {
        return updatePartialProduct.execute(
                new UpdateProduct.Input(productId,
                        putProductRequestDTO.price(),
                        putProductRequestDTO.status(),
                        putProductRequestDTO.quantity()
                )
        );
    }
}
