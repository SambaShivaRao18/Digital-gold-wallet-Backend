package com.dgw.backend.service;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.TransactionHistoryResponse;
import org.springframework.data.domain.Pageable;

public interface TransactionHistoryService {
    PagedResponse<TransactionHistoryResponse> getByUserId(Integer userId, Pageable pageable);
}