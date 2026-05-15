package com.coffee_shop.config.services;

import com.coffee_shop.domain.gateway.ProductRepositoryGateway;
import com.coffee_shop.domain.gateway.PurchaseRepositoryGateway;
import com.coffee_shop.domain.service.product.CreateProduct;
import com.coffee_shop.domain.service.product.FindAllProducts;
import com.coffee_shop.domain.service.product.FindProductById;
import com.coffee_shop.domain.service.product.UpdateProduct;
import com.coffee_shop.domain.service.purchase.CreatePurchase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {
    @Bean
    public CreateProduct createProduct(ProductRepositoryGateway productRepositoryGateway) {
        return new CreateProduct(productRepositoryGateway);
    }
    @Bean
    public FindAllProducts findAllProducts(ProductRepositoryGateway productRepositoryGateway) {
        return new FindAllProducts(productRepositoryGateway);
    }
    @Bean
    public FindProductById findProductById(ProductRepositoryGateway productRepositoryGateway) {
        return new FindProductById(productRepositoryGateway);
    }
    @Bean
    public UpdateProduct updateProduct(ProductRepositoryGateway productRepositoryGateway) {
        return new UpdateProduct(productRepositoryGateway);
    }

    @Bean
    public CreatePurchase createPurchase(PurchaseRepositoryGateway purchaseRepositoryGateway,
                                         ProductRepositoryGateway productRepositoryGateway) {
        return new CreatePurchase(purchaseRepositoryGateway, productRepositoryGateway);
    }
}
