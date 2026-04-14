package com.agrimarket.dto;

import lombok.*;

/**
 * DTO for placing new orders.
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class OrderDTO {
    private String shippingAddress;
    private String paymentMethod; // "COD", "ONLINE"
}
