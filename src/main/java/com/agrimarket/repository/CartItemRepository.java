package com.agrimarket.repository;

import com.agrimarket.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for CartItem entity database operations.
 */
@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
