package com.dgw.backend.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhysicalTransactionResponse {

    private Integer transactionId;
    private Integer userId;
    private LocalDateTime dateOfDelivery;
    private BigDecimal quantity;
    private String deliveryStreet;
    private String deliveryCity;
    private String deliveryState;
    private String deliveryPostalCode;
    private String deliveryCountry;
    private String vendorName;
    private String branchStreet;
    private String branchCity;
    private String branchState;
}