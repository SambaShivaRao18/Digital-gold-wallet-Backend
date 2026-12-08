package com.dgw.backend.service.impl;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.PaymentResponse;
import com.dgw.backend.entity.Payment;
import com.dgw.backend.mapper.PaymentMapper;
import com.dgw.backend.repository.PaymentRepository;
import com.dgw.backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentServiceImplTest {

    @Mock private PaymentRepository repository;
    @Mock private UserRepository userRepository;
    @Mock private PaymentMapper mapper;

    @InjectMocks private PaymentServiceImpl service;

    @Test
    void getByUserId_returnsPage() {
        PageRequest pageable = PageRequest.of(0, 10);
        Payment payment = Payment.builder().paymentId(1).build();
        PaymentResponse resp = PaymentResponse.builder().paymentId(1).paymentMethod("Google Pay").build();

        when(userRepository.existsById(1)).thenReturn(true);
        when(repository.findByUserUserId(1, pageable)).thenReturn(new PageImpl<>(List.of(payment)));
        when(mapper.toResponse(payment)).thenReturn(resp);

        PagedResponse<PaymentResponse> res = service.getByUserId(1, pageable);
        assertEquals("Google Pay", res.getContent().get(0).getPaymentMethod());
    }
}