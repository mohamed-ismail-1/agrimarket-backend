package com.agrimarket.service;

import com.agrimarket.dto.ProductDTO;
import com.agrimarket.exception.ResourceNotFoundException;
import com.agrimarket.model.Category;
import com.agrimarket.model.Product;
import com.agrimarket.repository.CategoryRepository;
import com.agrimarket.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for product-related business logic including CRUD operations.
 */
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    /**
     * Gets all active products.
     */
    public List<Product> getAllProducts() {
        return productRepository.findByIsActiveTrue();
    }

    /**
     * Gets all products including inactive (admin use).
     */
    public List<Product> getAllProductsAdmin() {
        return productRepository.findAll();
    }

    /**
     * Gets a single product by ID.
     */
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
    }

    /**
     * Gets products by category ID.
     */
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryIdAndIsActiveTrue(categoryId);
    }

    /**
     * Searches products by keyword and optional category filter.
     */
    public List<Product> searchProducts(String keyword, Long categoryId) {
        return productRepository.searchProducts(keyword, categoryId);
    }

    /**
     * Creates a new product (admin only).
     */
    public Product createProduct(ProductDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", dto.getCategoryId()));

        Product product = Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .stockQuantity(dto.getStockQuantity())
                .imageUrl(dto.getImageUrl())
                .unit(dto.getUnit())
                .brand(dto.getBrand())
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .category(category)
                .build();

        return productRepository.save(product);
    }

    /**
     * Updates an existing product (admin only).
     */
    public Product updateProduct(Long id, ProductDTO dto) {
        Product product = getProductById(id);

        // Update fields
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());
        product.setImageUrl(dto.getImageUrl());
        product.setUnit(dto.getUnit());
        product.setBrand(dto.getBrand());

        if (dto.getIsActive() != null) {
            product.setIsActive(dto.getIsActive());
        }

        // Update category if changed
        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category", "id", dto.getCategoryId()));
            product.setCategory(category);
        }

        return productRepository.save(product);
    }

    /**
     * Deletes a product by ID (admin only).
     */
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }
}
