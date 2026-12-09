package com.dgw.backend.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VirtualHoldingResponse {

    private Integer holdingId;
    private Integer userId;
    private LocalDateTime date;
    private String vendorName;
    private String branchStreet;
    private String branchCity;
    private String branchState;
    private BigDecimal quantity;
}