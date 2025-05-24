package info.trangiabao.springreactive.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import info.trangiabao.springreactive.entity.Product;

public interface ProductRepository extends ReactiveCrudRepository<Product, Integer> {
    // Return Mono<T> or Flux<T> instead of T
    // Mono for a single result, Flux for multiple results
}

