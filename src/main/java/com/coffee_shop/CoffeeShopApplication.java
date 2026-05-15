package com.coffee_shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import org.springframework.web.reactive.config.EnableWebFlux;

@SpringBootApplication(scanBasePackages = {
		"com.coffee_shop.infra.adapters.in.rest",
		"com.coffee_shop.infra.adapters.out.datasource.repository",
		"com.coffee_shop.config.services",
		"com.coffee_shop.config.handler"
})
@EnableR2dbcRepositories(basePackages = "com.coffee_shop.infra.adapters.out.datasource.repository")
@EnableWebFlux
public class CoffeeShopApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoffeeShopApplication.class, args);
	}

}
