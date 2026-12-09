package com.dgw.backend.service;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VirtualHoldingResponse;
import org.springframework.data.domain.Pageable;

public interface VirtualHoldingService {
    PagedResponse<VirtualHoldingResponse> getByUserId(Integer userId, Pageable pageable);
}