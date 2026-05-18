package com.example.session04_ex04.service;

import com.example.session04_ex04.dto.ProductRequest;
import com.example.session04_ex04.dto.ProductResponse;
import java.util.List;
import java.util.Optional;

public interface IProductService {
    List<ProductResponse> getAllProducts();
    Optional<ProductResponse> getProductById(String productId);
    ProductResponse createProduct(ProductRequest request);
    ProductResponse updateProduct(String productId, ProductRequest request);
    void deleteProduct(String productId);
    boolean existsById(String productId);
}