package com.agrimarket.service;

import com.agrimarket.dto.CartItemDTO;
import com.agrimarket.exception.BadRequestException;
import com.agrimarket.exception.ResourceNotFoundException;
import com.agrimarket.model.*;
import com.agrimarket.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service layer for cart management including add, update, and remove operations.
 */
@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    /**
     * Gets the cart for a specific user. Creates one if it doesn't exist.
     */
    public Cart getCartByUserEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));

        return cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder().user(user).build();
                    return cartRepository.save(newCart);
                });
    }

    /**
     * Adds a product to the user's cart or updates quantity if already exists.
     */
    @Transactional
    public Cart addToCart(String email, CartItemDTO dto) {
        Cart cart = getCartByUserEmail(email);

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", dto.getProductId()));

        // Check stock availability
        if (product.getStockQuantity() < dto.getQuantity()) {
            throw new BadRequestException("Insufficient stock. Available: " + product.getStockQuantity());
        }

        // Check if product already exists in cart
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(dto.getProductId()))
                .findFirst();

        if (existingItem.isPresent()) {
            // Update quantity if product already in cart
            CartItem item = existingItem.get();
            int newQty = item.getQuantity() + dto.getQuantity();
            if (newQty > product.getStockQuantity()) {
                throw new BadRequestException("Cannot add more. Stock limit: " + product.getStockQuantity());
            }
            item.setQuantity(newQty);
            cartItemRepository.save(item);
        } else {
            // Add new item to cart
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(dto.getQuantity())
                    .build();
            cart.getItems().add(newItem);
            cartItemRepository.save(newItem);
        }

        return cartRepository.findById(cart.getId()).orElse(cart);
    }

    /**
     * Updates the quantity of a specific cart item.
     */
    @Transactional
    public Cart updateCartItem(String email, Long itemId, Integer quantity) {
        Cart cart = getCartByUserEmail(email);

        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("CartItem", "id", itemId));

        // Verify item belongs to this user's cart
        if (!item.getCart().getId().equals(cart.getId())) {
            throw new BadRequestException("Cart item does not belong to your cart");
        }

        if (quantity <= 0) {
            // Remove item if quantity is zero or negative
            cart.getItems().remove(item);
            cartItemRepository.delete(item);
        } else {
            // Check stock
            if (quantity > item.getProduct().getStockQuantity()) {
                throw new BadRequestException("Insufficient stock. Available: " + item.getProduct().getStockQuantity());
            }
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }

        return cartRepository.findById(cart.getId()).orElse(cart);
    }

    /**
     * Removes a specific item from the cart.
     */
    @Transactional
    public Cart removeFromCart(String email, Long itemId) {
        Cart cart = getCartByUserEmail(email);

        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("CartItem", "id", itemId));

        if (!item.getCart().getId().equals(cart.getId())) {
            throw new BadRequestException("Cart item does not belong to your cart");
        }

        cart.getItems().remove(item);
        cartItemRepository.delete(item);

        return cartRepository.findById(cart.getId()).orElse(cart);
    }

    /**
     * Clears all items from the user's cart.
     */
    @Transactional
    public void clearCart(String email) {
        Cart cart = getCartByUserEmail(email);
        cart.getItems().clear();
        cartRepository.save(cart);
    }
}
