package com.example.storeapp_consumer_eureka_feign.fallback;

import com.example.storeapp_consumer_eureka_feign.model.Product;
import com.example.storeapp_consumer_eureka_feign.proxy.ProductServiceProxy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceFallback implements ProductServiceProxy {


    @Override
    public Product getProductById(Long id) {
        return new Product();
    }

    @Override
    public List<Product> getAllProducts() {
        return new ArrayList<>();
    }
}
