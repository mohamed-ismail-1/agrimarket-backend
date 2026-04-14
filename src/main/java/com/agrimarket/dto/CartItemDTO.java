package com.agrimarket.dto;

import lombok.*;

/**
 * DTO for adding/updating items in the cart.
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class CartItemDTO {
    private Long productId;
    private Integer quantity;
}
