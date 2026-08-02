package com.springboot.product_service.service;

import com.springboot.product_service.entity.Product;
import com.springboot.product_service.exception.ResourceNotFoundException;
import com.springboot.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    // Get all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Get product by ID
    public Product getProductById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found with id " + id));
    }

    // Create product
    public Product createProduct(Product product) {
        return repository.save(product);
    }

    // Bulk create
    public List<Product> createProducts(List<Product> products) {
        return repository.saveAll(products);
    }

    // Update product
    public Product updateProduct(Long id, Product product) {

        Product existing = getProductById(id);

        existing.setProductName(product.getProductName());
        existing.setCategory(product.getCategory());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        existing.setBrand(product.getBrand());

        return repository.save(existing);
    }

    // Delete product
    public void deleteProduct(Long id) {

        Product product = getProductById(id);

        repository.delete(product);
    }

    // Bulk delete
    public void deleteProducts(List<Long> ids) {
        repository.deleteAllById(ids);
    }

    // Truncate products table
    public void deleteAllProducts() {
        repository.truncateProducts();
    }
}