package com.agrimarket.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

/**
 * DTO for creating and updating products.
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ProductDTO {

    private Long id;

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 200)
    private String name;

    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock cannot be negative")
    private Integer stockQuantity;

    private String imageUrl;
    private String unit;
    private String brand;
    private Boolean isActive;
    private Double rating;

    @NotNull(message = "Category ID is required")
    private Long categoryId;
    private String categoryName;
}
