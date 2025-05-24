package info.trangiabao.springreactive.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import info.trangiabao.springreactive.entity.Product;
import info.trangiabao.springreactive.handler.ProductHandler;
import info.trangiabao.springreactive.service.ProductService;

@Configuration
public class RoutesConfig {

    private final ProductService productService;

    public RoutesConfig(ProductService productService) {
        this.productService = productService;
    }

    @Bean
    public RouterFunction<ServerResponse> router(ProductHandler productHandler) {
        return RouterFunctions
            .route()
            .GET("/products-2", productHandler.getAllProducts())
            .build();
    }



}
