package com.agrimarket.service;

import com.agrimarket.dto.OrderDTO;
import com.agrimarket.exception.BadRequestException;
import com.agrimarket.exception.ResourceNotFoundException;
import com.agrimarket.model.*;
import com.agrimarket.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for order management including placing orders and order status updates.
 */
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartService cartService;

    /**
     * Places a new order from the user's cart contents.
     */
    @Transactional
    public Order placeOrder(String email, OrderDTO dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new BadRequestException("Your cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new BadRequestException("Your cart is empty. Add products before placing an order.");
        }

        // Create the order
        Order order = Order.builder()
                .user(user)
                .shippingAddress(dto.getShippingAddress())
                .paymentMethod(dto.getPaymentMethod() != null ? dto.getPaymentMethod() : "COD")
                .totalAmount(cart.getTotalPrice())
                .status(Order.OrderStatus.PENDING)
                .build();

        // Convert cart items to order items and deduct stock
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();

            // Verify stock availability
            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new BadRequestException(
                    "Insufficient stock for " + product.getName() +
                    ". Available: " + product.getStockQuantity()
                );
            }

            // Create order item with price snapshot
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(cartItem.getQuantity())
                    .price(product.getPrice())
                    .build();

            order.getItems().add(orderItem);

            // Deduct stock
            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.save(product);
        }

        Order savedOrder = orderRepository.save(order);

        // Clear the cart after order is placed
        cartService.clearCart(email);

        return savedOrder;
    }

    /**
     * Gets all orders for a specific user.
     */
    public List<Order> getUserOrders(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
        return orderRepository.findByUserIdOrderByOrderDateDesc(user.getId());
    }

    /**
     * Gets a specific order by ID.
     */
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
    }

    /**
     * Gets all orders (admin only).
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByOrderDateDesc();
    }

    /**
     * Updates the status of an order (admin only).
     */
    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        try {
            order.setStatus(Order.OrderStatus.valueOf(status.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid order status: " + status);
        }
        return orderRepository.save(order);
    }
}
