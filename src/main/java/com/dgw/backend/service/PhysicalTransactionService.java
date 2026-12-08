package com.dgw.backend.service;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.PhysicalTransactionResponse;
import org.springframework.data.domain.Pageable;

public interface PhysicalTransactionService {
    PagedResponse<PhysicalTransactionResponse> getByUserId(Integer userId, Pageable pageable);
}