package com.agrimarket.repository;

import com.agrimarket.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Order entity database operations.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Find all orders for a specific user, ordered by date descending
    List<Order> findByUserIdOrderByOrderDateDesc(Long userId);

    // Find all orders (for admin), ordered by date descending
    List<Order> findAllByOrderByOrderDateDesc();
}
