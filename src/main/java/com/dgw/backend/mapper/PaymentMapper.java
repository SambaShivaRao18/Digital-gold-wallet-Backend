package com.dgw.backend.mapper;

import com.dgw.backend.dto.response.PaymentResponse;
import com.dgw.backend.entity.Payment;
import com.dgw.backend.entity.User;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    public PaymentResponse toResponse(Payment payment) {
        User user = payment.getUser();
        return PaymentResponse.builder()
                .paymentId(payment.getPaymentId())
                .userId(user != null ? user.getUserId() : null)
                .date(payment.getCreatedAt())
                .amount(payment.getAmount())
                .paymentMethod(payment.getPaymentMethod())
                .transactionType(payment.getTransactionType())
                .paymentStatus(payment.getPaymentStatus())
                .build();
    }
}