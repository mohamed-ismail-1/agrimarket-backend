package com.agrimarket.controller;

import com.agrimarket.dto.ApiResponse;
import com.agrimarket.dto.OrderDTO;
import com.agrimarket.model.Order;
import com.agrimarket.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for order management endpoints.
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    private final OrderService orderService;

    /**
     * POST /api/orders/place - Place a new order from cart.
     */
    @PostMapping("/place")
    public ResponseEntity<ApiResponse> placeOrder(Authentication auth,
                                                    @RequestBody OrderDTO dto) {
        Order order = orderService.placeOrder(auth.getName(), dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order placed successfully", order));
    }

    /**
     * GET /api/orders - Get all orders for the current user.
     */
    @GetMapping
    public ResponseEntity<ApiResponse> getUserOrders(Authentication auth) {
        List<Order> orders = orderService.getUserOrders(auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Orders retrieved", orders));
    }

    /**
     * GET /api/orders/{id} - Get order by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getOrderById(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(ApiResponse.success("Order retrieved", order));
    }
}
