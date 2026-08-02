package com.springboot.product_service.controller;
import com.springboot.product_service.entity.Product;
import com.springboot.product_service.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    // Create product
    @PostMapping
    public Product createProduct(@Valid @RequestBody Product product) {
        return service.createProduct(product);
    }

    // Bulk create
    @PostMapping("/bulk")
    public List<Product> createProducts(@RequestBody List<Product> products) {
        return service.createProducts(products);
    }

    // Update product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @Valid @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product deleted successfully.";
    }

    // Bulk delete
    @DeleteMapping("/bulk")
    public String deleteProducts(@RequestBody List<Long> ids) {
        service.deleteProducts(ids);
        return "Selected products deleted successfully.";
    }

    // Delete all
    @DeleteMapping
    public String deleteAllProducts() {
        service.deleteAllProducts();
        return "Products table truncated successfully.";
    }
}
