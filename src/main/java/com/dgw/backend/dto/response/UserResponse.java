package com.dgw.backend.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private Integer userId;
    private String name;
    private String email;
    private Integer addressId;
    private String street;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private BigDecimal balance;
    private LocalDateTime createdAt;
}