package com.agrimarket.controller;

import com.agrimarket.dto.ApiResponse;
import com.agrimarket.model.Order;
import com.agrimarket.model.Product;
import com.agrimarket.service.OrderService;
import com.agrimarket.service.ProductService;
import com.agrimarket.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for admin-only endpoints.
 * Requires ADMIN role for access.
 */
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final OrderService orderService;
    private final ProductService productService;
    private final UserService userService;

    /**
     * GET /api/admin/orders - Get all orders (admin view).
     */
    @GetMapping("/orders")
    public ResponseEntity<ApiResponse> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(ApiResponse.success("All orders retrieved", orders));
    }

    /**
     * PUT /api/admin/orders/{id}/status?status=xxx - Update order status.
     */
    @PutMapping("/orders/{id}/status")
    public ResponseEntity<ApiResponse> updateOrderStatus(@PathVariable Long id,
                                                          @RequestParam String status) {
        Order order = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Order status updated", order));
    }

    /**
     * GET /api/admin/products - Get all products including inactive.
     */
    @GetMapping("/products")
    public ResponseEntity<ApiResponse> getAllProductsAdmin() {
        List<Product> products = productService.getAllProductsAdmin();
        return ResponseEntity.ok(ApiResponse.success("All products retrieved", products));
    }

    /**
     * GET /api/admin/users - Get all registered users.
     */
    @GetMapping("/users")
    public ResponseEntity<ApiResponse> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.success("All users retrieved", userService.getAllUsers()));
    }

    /**
     * GET /api/admin/dashboard - Get dashboard statistics.
     */
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse> getDashboard() {
        var stats = new java.util.HashMap<String, Object>();
        stats.put("totalProducts", productService.getAllProductsAdmin().size());
        stats.put("totalOrders", orderService.getAllOrders().size());
        stats.put("totalUsers", userService.getAllUsers().size());
        return ResponseEntity.ok(ApiResponse.success("Dashboard data", stats));
    }
}
