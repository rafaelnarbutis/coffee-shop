package com.coffee_shop;

import org.springframework.boot.SpringApplication;

public class TestCoffeeShopApplication {

	public static void main(String[] args) {
		SpringApplication.from(CoffeeShopApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
