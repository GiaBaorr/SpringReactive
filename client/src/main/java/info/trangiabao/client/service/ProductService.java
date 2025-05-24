package info.trangiabao.client.service;

import org.springframework.stereotype.Service;

import info.trangiabao.client.entity.Product;
import info.trangiabao.client.proxy.ProductProxy;
import reactor.core.publisher.Flux;

@Service
public class ProductService {

    private final ProductProxy productProxy;

    public ProductService(ProductProxy productProxy) {
        this.productProxy = productProxy;
    }

    public Flux<Product> getAllProducts() {
        return productProxy.getAllProducts();
    }
}
