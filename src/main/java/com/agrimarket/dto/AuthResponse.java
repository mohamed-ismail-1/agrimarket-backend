package com.agrimarket.dto;

import lombok.*;

/**
 * DTO for authentication response containing JWT token and user details.
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AuthResponse {
    private String token;
    private String email;
    private String fullName;
    private String role;
    private Long userId;
}
