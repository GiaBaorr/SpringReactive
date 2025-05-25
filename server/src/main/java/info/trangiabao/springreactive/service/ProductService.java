package info.trangiabao.springreactive.service;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import info.trangiabao.springreactive.entity.Product;
import info.trangiabao.springreactive.repository.ProductRepository;
import reactor.core.publisher.Flux;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Total time: number of products * 5 seconds
    // The client will receive the products in 5-second intervals
    public Flux<Product> getAllProducts() {
        return productRepository
            .findAll()
            .delayElements(Duration.ofSeconds(5));
    }

    public Flux<Product> getAll() {
        var p1 = new Product();
        p1.setName("Product 1");
        var p2 = new Product();
        var p3 = new Product();
        p3.setName("Product 2");

        return Flux
            .fromStream(Stream.of(p1, p2, p3))
            .delayElements(Duration.ofSeconds(2));
    }
}
