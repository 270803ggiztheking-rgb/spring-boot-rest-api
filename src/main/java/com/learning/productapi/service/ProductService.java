package com.learning.productapi.service;

import com.learning.productapi.dto.ProductRequestDTO;
import com.learning.productapi.dto.ProductResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Product Service Interface
 * 
 * Defines business logic operations for products
 * Follows interface segregation principle
 */
public interface ProductService {

    /**
     * Get all products with pagination
     */
    Page<ProductResponseDTO> getAllProducts(Pageable pageable);

    /**
     * Get product by ID
     */
    ProductResponseDTO getProductById(Long id);

    /**
     * Create new product
     */
    ProductResponseDTO createProduct(ProductRequestDTO productRequest);

    /**
     * Update existing product
     */
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequest);

    /**
     * Delete product
     */
    void deleteProduct(Long id);

    /**
     * Search products by name
     */
    Page<ProductResponseDTO> searchProductsByName(String name, Pageable pageable);

    /**
     * Get products by category
     */
    List<ProductResponseDTO> getProductsByCategory(String category);
}
