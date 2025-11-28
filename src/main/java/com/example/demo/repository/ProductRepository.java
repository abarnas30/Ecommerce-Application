package com.example.demo.repository;

import com.example.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Find products by brand
    List<Product> findByBrand(String brand);

    // Find products by category
    List<Product> findByCategory(String category);

    // Find products by name containing
    List<Product> findByNameContainingIgnoreCase(String name);

    // Find products with stock greater than 0
    List<Product> findByStockGreaterThan(Integer stock);

    // Find products by price range
    List<Product> findByPriceBetween(Double minPrice, Double maxPrice);

    // Check if product exists by name and brand
    boolean existsByNameAndBrand(String name, String brand);
}
