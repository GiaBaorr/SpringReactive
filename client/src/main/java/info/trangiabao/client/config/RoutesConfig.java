package info.trangiabao.client.config;

import static org.springframework.web.reactive.function.server.RouterFunctions.route;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import info.trangiabao.client.handler.ProductHandler;
import info.trangiabao.client.proxy.ProductProxy;

@Configuration
public class RoutesConfig {

    @Bean
    public RouterFunction<ServerResponse> router(ProductHandler productHandler) {
        return route()
            .GET("/all", productHandler::getAllProducts)
            .build();

    }


}
