package com.example.session04_ex04.controller;

import com.example.session04_ex04.dto.DeleteResponse;
import com.example.session04_ex04.dto.ProductRequest;
import com.example.session04_ex04.dto.ProductResponse;
import com.example.session04_ex04.service.IProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;

    // GET all products
    @GetMapping("/products")
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // GET product by ID
    @GetMapping("/products/{productId}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable String productId) {
        return productService.getProductById(productId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // POST - create new product
    @PostMapping("/products")
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest request) {
        ProductResponse newProduct = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

    // PUT - update entire product (đã sửa đúng)
    @PutMapping("/products/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable String productId,
            @Valid @RequestBody ProductRequest request) {

        // Kiểm tra sản phẩm có tồn tại không
        if (!productService.existsById(productId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        ProductResponse updated = productService.updateProduct(productId, request);
        return ResponseEntity.ok(updated);
    }

    // DELETE - delete product
    @DeleteMapping("/products/{productId}")
    public ResponseEntity<DeleteResponse> deleteProduct(@PathVariable String productId) {
        // Kiểm tra sản phẩm có tồn tại không
        if (!productService.existsById(productId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        productService.deleteProduct(productId);

        // Trả về thông báo xác nhận (không trả về body rỗng)
        DeleteResponse response = new DeleteResponse(
                "Product deleted successfully",
                productId
        );
        return ResponseEntity.ok(response);
    }
}