package com.dgw.backend.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionHistoryResponse {

    private Integer transactionId;
    private Integer userId;
    private LocalDateTime date;
    private BigDecimal quantity;
    private BigDecimal amount;
    private String transactionType;
    private String transactionStatus;
    private String vendorName;
    private String branchStreet;
    private String branchCity;
    private String branchState;
}