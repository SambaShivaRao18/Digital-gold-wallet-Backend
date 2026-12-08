package com.dgw.backend.service.impl;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorBranchResponse;
import com.dgw.backend.entity.VendorBranch;
import com.dgw.backend.exception.ResourceNotFoundException;
import com.dgw.backend.mapper.VendorBranchMapper;
import com.dgw.backend.repository.AddressRepository;
import com.dgw.backend.repository.VendorBranchRepository;
import com.dgw.backend.repository.VendorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VendorBranchServiceImplTest {

    @Mock private VendorBranchRepository branchRepository;
    @Mock private VendorRepository vendorRepository;
    @Mock private AddressRepository addressRepository;
    @Mock private VendorBranchMapper mapper;

    @InjectMocks private VendorBranchServiceImpl service;

    @Test
    void getBranchesByVendorId_returnsJoinedBranches() {
        PageRequest pageable = PageRequest.of(0, 10);
        VendorBranch branch = VendorBranch.builder().branchId(1).quantity(BigDecimal.TEN).build();
        VendorBranchResponse resp = VendorBranchResponse.builder()
                .branchId(1)
                .vendorName("Sona Jewelers")
                .city("Mumbai")
                .quantity(BigDecimal.TEN)
                .build();

        when(vendorRepository.existsById(1)).thenReturn(true);
        when(branchRepository.findByVendorVendorId(1, pageable)).thenReturn(new PageImpl<>(List.of(branch)));
        when(mapper.toResponse(branch)).thenReturn(resp);

        PagedResponse<VendorBranchResponse> result = service.getBranchesByVendorId(1, pageable);

        assertEquals(1, result.getContent().size());
        assertEquals("Mumbai", result.getContent().get(0).getCity());
    }

    @Test
    void getBranchesByVendorId_whenVendorNotFound_throws() {
        when(vendorRepository.existsById(99)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> service.getBranchesByVendorId(99, PageRequest.of(0, 10)));
    }
}