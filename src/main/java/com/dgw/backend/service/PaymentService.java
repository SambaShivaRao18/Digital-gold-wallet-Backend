package com.dgw.backend.service;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.PaymentResponse;
import org.springframework.data.domain.Pageable;

public interface PaymentService {
    PagedResponse<PaymentResponse> getByUserId(Integer userId, Pageable pageable);
}