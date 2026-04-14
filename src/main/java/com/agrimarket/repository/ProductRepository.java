package com.agrimarket.repository;

import com.agrimarket.model.Product;
import com.agrimarket.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Product entity database operations.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Find products by category
    List<Product> findByCategory(Category category);
    List<Product> findByCategoryId(Long categoryId);

    // Search products by name (case-insensitive)
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchByName(@Param("keyword") String keyword);

    // Find active products only
    List<Product> findByIsActiveTrue();

    // Find products by category with active status
    List<Product> findByCategoryIdAndIsActiveTrue(Long categoryId);

    // Search with filters
    @Query("SELECT p FROM Product p WHERE " +
           "(:keyword IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
           "(:categoryId IS NULL OR p.category.id = :categoryId) AND " +
           "p.isActive = true")
    List<Product> searchProducts(@Param("keyword") String keyword,
                                  @Param("categoryId") Long categoryId);
}
