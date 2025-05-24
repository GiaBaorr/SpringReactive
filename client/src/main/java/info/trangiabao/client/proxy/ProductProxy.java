package info.trangiabao.client.proxy;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import info.trangiabao.client.entity.Product;
import reactor.core.publisher.Flux;

@Component
public class ProductProxy {
    private final WebClient webClient;

    public ProductProxy(WebClient webClient) {
        this.webClient = webClient;
    }

    public Flux<Product> getAllProducts() {
        return webClient
            .get()
            .uri("/products")
            .exchangeToFlux(res -> res.bodyToFlux(Product.class));
    }




}
