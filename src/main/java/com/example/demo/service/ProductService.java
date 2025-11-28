package com.example.demo.service;

import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    /**
     * Get all products
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Get product by ID
     */
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
    }

    /**
     * Create a new product
     */
    public Product createProduct(Product product) {
        if (productRepository.existsByNameAndBrand(product.getName(), product.getBrand())) {
            throw new IllegalArgumentException("Product with name '" + product.getName() + "' and brand '" + product.getBrand() + "' already exists");
        }
        return productRepository.save(product);
    }

    /**
     * Update an existing product
     */
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);

        if (productDetails.getName() != null && !productDetails.getName().isBlank()) {
            product.setName(productDetails.getName());
        }
        if (productDetails.getBrand() != null && !productDetails.getBrand().isBlank()) {
            product.setBrand(productDetails.getBrand());
        }
        if (productDetails.getCategory() != null && !productDetails.getCategory().isBlank()) {
            product.setCategory(productDetails.getCategory());
        }
        if (productDetails.getPrice() != null) {
            product.setPrice(productDetails.getPrice());
        }
        if (productDetails.getStock() != null) {
            product.setStock(productDetails.getStock());
        }
        if (productDetails.getDescription() != null) {
            product.setDescription(productDetails.getDescription());
        }
        if (productDetails.getWarrantyPeriod() != null && !productDetails.getWarrantyPeriod().isBlank()) {
            product.setWarrantyPeriod(productDetails.getWarrantyPeriod());
        }

        return productRepository.save(product);
    }

    /**
     * Delete a product by ID
     */
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.deleteById(id);
    }

    /**
     * Delete all products
     */
    public void deleteAllProducts() {
        productRepository.deleteAll();
    }

    /**
     * Find products by brand
     */
    public List<Product> findByBrand(String brand) {
        return productRepository.findByBrand(brand);
    }

    /**
     * Find products by category
     */
    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    /**
     * Search products by name
     */
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    /**
     * Find available products (stock > 0)
     */
    public List<Product> findAvailableProducts() {
        return productRepository.findByStockGreaterThan(0);
    }

    /**
     * Find products by price range
     */
    public List<Product> findByPriceRange(Double minPrice, Double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    /**
     * Update product stock
     */
    public Product updateStock(Long id, Integer newStock) {
        Product product = getProductById(id);
        product.setStock(newStock);
        return productRepository.save(product);
    }
}
