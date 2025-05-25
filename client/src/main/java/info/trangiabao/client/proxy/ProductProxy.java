package info.trangiabao.client.proxy;

import org.apache.commons.logging.Log;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;

import info.trangiabao.client.entity.Product;
import info.trangiabao.client.exception.ProductException;
import reactor.core.publisher.Flux;
import reactor.util.Logger;

@Component
public class ProductProxy {
    private final WebClient webClient;

    public ProductProxy(WebClient webClient) {
        this.webClient = webClient;
    }

    public Flux<Product> getAllProducts() {
        return webClient
            .get()
            .uri("/products-2")
            .exchangeToFlux(res -> res.bodyToFlux(Product.class))
//            .onErrorResume(e -> Flux.empty())
//            .onErrorResume(WebClientRequestException.class, e -> Flux.empty())
//            .onErrorResume(e -> e.getMessage() == null, e -> Flux.empty()) // retrieve exception and handle
//            .onErrorMap(e -> new ProductException()) // map to custom exception -> to handle somewhere else
            .doOnNext(p -> { System.out.println("Product: " + p.getName().isEmpty()); })
            .onErrorContinue((e, o) -> { System.out.println("Error: " + e.getMessage());})
            .retry(2);
    }




}
