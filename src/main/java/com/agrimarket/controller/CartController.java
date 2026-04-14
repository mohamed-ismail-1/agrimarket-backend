package com.agrimarket.controller;

import com.agrimarket.dto.ApiResponse;
import com.agrimarket.dto.CartItemDTO;
import com.agrimarket.model.Cart;
import com.agrimarket.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for cart management endpoints.
 * All endpoints require user authentication.
 */
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    private final CartService cartService;

    /**
     * GET /api/cart - Get the current user's cart.
     */
    @GetMapping
    public ResponseEntity<ApiResponse> getCart(Authentication auth) {
        Cart cart = cartService.getCartByUserEmail(auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Cart retrieved", cart));
    }

    /**
     * POST /api/cart/add - Add a product to the cart.
     */
    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addToCart(Authentication auth,
                                                  @RequestBody CartItemDTO dto) {
        Cart cart = cartService.addToCart(auth.getName(), dto);
        return ResponseEntity.ok(ApiResponse.success("Product added to cart", cart));
    }

    /**
     * PUT /api/cart/update/{itemId}?quantity=xxx - Update cart item quantity.
     */
    @PutMapping("/update/{itemId}")
    public ResponseEntity<ApiResponse> updateCartItem(Authentication auth,
                                                       @PathVariable Long itemId,
                                                       @RequestParam Integer quantity) {
        Cart cart = cartService.updateCartItem(auth.getName(), itemId, quantity);
        return ResponseEntity.ok(ApiResponse.success("Cart updated", cart));
    }

    /**
     * DELETE /api/cart/remove/{itemId} - Remove an item from the cart.
     */
    @DeleteMapping("/remove/{itemId}")
    public ResponseEntity<ApiResponse> removeFromCart(Authentication auth,
                                                       @PathVariable Long itemId) {
        Cart cart = cartService.removeFromCart(auth.getName(), itemId);
        return ResponseEntity.ok(ApiResponse.success("Item removed from cart", cart));
    }

    /**
     * DELETE /api/cart/clear - Clear all items from the cart.
     */
    @DeleteMapping("/clear")
    public ResponseEntity<ApiResponse> clearCart(Authentication auth) {
        cartService.clearCart(auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Cart cleared"));
    }
}
