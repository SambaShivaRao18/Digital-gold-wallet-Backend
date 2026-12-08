package com.dgw.backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorRequest {

    @NotBlank(message = "Vendor name is required")
    @Size(max = 100, message = "Vendor name cannot exceed 100 characters")
    private String vendorName;

    private String description;

    @Size(max = 100)
    private String contactPersonName;

    @Size(max = 100)
    private String contactEmail;

    @Size(max = 20)
    private String contactPhone;

    @Size(max = 255)
    private String websiteUrl;

    @NotNull(message = "Total gold quantity is required")
    @DecimalMin(value = "0.00", message = "Gold quantity cannot be negative")
    private BigDecimal totalGoldQuantity;

    @NotNull(message = "Current gold price is required")
    @DecimalMin(value = "0.00", message = "Gold price cannot be negative")
    private BigDecimal currentGoldPrice;

    private String street;
    private String city;
    private String state;
    private String postalCode;
    private String country;
}