package com.example.session04_ex04.service.impl;

import com.example.session04_ex04.dto.ProductRequest;
import com.example.session04_ex04.dto.ProductResponse;
import com.example.session04_ex04.model.Product;
import com.example.session04_ex04.repository.IProductRepository;
import com.example.session04_ex04.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {

    private final IProductRepository productRepository;

    private ProductResponse convertToResponse(Product product) {
        return new ProductResponse(
                product.getProductId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    private Product convertToEntity(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        return product;
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProductResponse> getProductById(String productId) {
        return productRepository.findById(productId)
                .map(this::convertToResponse);
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        Product product = convertToEntity(request);
        product.setProductId(java.util.UUID.randomUUID().toString());
        Product saved = productRepository.save(product);
        return convertToResponse(saved);
    }

    @Override
    public ProductResponse updateProduct(String productId, ProductRequest request) {
        Product existing = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        existing.setName(request.getName());
        existing.setCategory(request.getCategory());
        existing.setPrice(request.getPrice());
        existing.setQuantity(request.getQuantity());

        Product updated = productRepository.save(existing);
        return convertToResponse(updated);
    }

    @Override
    public void deleteProduct(String productId) {
        if (!productRepository.existsById(productId)) {
            throw new RuntimeException("Product not found with id: " + productId);
        }
        productRepository.deleteById(productId);
    }

    @Override
    public boolean existsById(String productId) {
        return productRepository.existsById(productId);
    }
}