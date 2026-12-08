package com.dgw.backend.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {

    private Integer paymentId;
    private Integer userId;
    private LocalDateTime date;
    private BigDecimal amount;
    private String paymentMethod;
    private String transactionType;
    private String paymentStatus;
}