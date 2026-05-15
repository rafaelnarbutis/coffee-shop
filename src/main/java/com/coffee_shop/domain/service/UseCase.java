package com.coffee_shop.domain.service;

public interface UseCase<I,O> {
    O execute(I input);
}
