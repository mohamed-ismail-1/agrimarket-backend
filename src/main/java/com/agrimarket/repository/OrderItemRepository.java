package com.agrimarket.repository;

import com.agrimarket.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for OrderItem entity database operations.
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
