package com.dgw.backend.service.impl;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VirtualHoldingResponse;
import com.dgw.backend.entity.VirtualGoldHolding;
import com.dgw.backend.mapper.VirtualHoldingMapper;
import com.dgw.backend.repository.UserRepository;
import com.dgw.backend.repository.VirtualHoldingRepository;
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
class VirtualHoldingServiceImplTest {

    @Mock private VirtualHoldingRepository repository;
    @Mock private UserRepository userRepository;
    @Mock private VirtualHoldingMapper mapper;

    @InjectMocks private VirtualHoldingServiceImpl service;

    @Test
    void getByUserId_returnsPage() {
        PageRequest pageable = PageRequest.of(0, 10);
        VirtualGoldHolding holding = VirtualGoldHolding.builder().holdingId(1).build();
        VirtualHoldingResponse resp = VirtualHoldingResponse.builder().holdingId(1).vendorName("Golden Heritage").build();

        when(userRepository.existsById(1)).thenReturn(true);
        when(repository.findByUserUserId(1, pageable)).thenReturn(new PageImpl<>(List.of(holding)));
        when(mapper.toResponse(holding)).thenReturn(resp);

        PagedResponse<VirtualHoldingResponse> res = service.getByUserId(1, pageable);
        assertEquals("Golden Heritage", res.getContent().get(0).getVendorName());
    }
}