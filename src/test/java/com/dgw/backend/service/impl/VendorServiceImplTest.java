package com.dgw.backend.service.impl;

import com.dgw.backend.dto.request.VendorRequest;
import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorResponse;
import com.dgw.backend.entity.Address;
import com.dgw.backend.entity.Vendor;
import com.dgw.backend.entity.VendorBranch;
import com.dgw.backend.exception.ResourceNotFoundException;
import com.dgw.backend.mapper.VendorMapper;
import com.dgw.backend.repository.AddressRepository;
import com.dgw.backend.repository.VendorBranchRepository;
import com.dgw.backend.repository.VendorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VendorServiceImplTest {

    @Mock private VendorRepository vendorRepository;
    @Mock private VendorBranchRepository vendorBranchRepository;
    @Mock private AddressRepository addressRepository;
    @Mock private VendorMapper vendorMapper;

    @InjectMocks private VendorServiceImpl vendorService;

    private Vendor sampleVendor;
    private VendorResponse sampleResponse;

    @BeforeEach
    void setUp() {
        sampleVendor = Vendor.builder()
                .vendorId(1)
                .vendorName("Sona Jewelers")
                .totalGoldQuantity(BigDecimal.valueOf(1000))
                .currentGoldPrice(BigDecimal.valueOf(6400))
                .build();

        sampleResponse = VendorResponse.builder()
                .vendorId(1)
                .vendorName("Sona Jewelers")
                .totalGoldQuantity(BigDecimal.valueOf(1000))
                .currentGoldPrice(BigDecimal.valueOf(6400))
                .build();
    }

    @Test
    void getAllVendors_returnsPagedResponse() {
        when(vendorRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(sampleVendor)));
        when(vendorMapper.toResponse(sampleVendor)).thenReturn(sampleResponse);

        PagedResponse<VendorResponse> result = vendorService.getAllVendors("", 0, 10);

        assertEquals(1, result.getContent().size());
        assertEquals("Sona Jewelers", result.getContent().get(0).getVendorName());
    }

    @Test
    void getVendorById_whenMissing_throwsNotFound() {
        when(vendorRepository.findById(99)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> vendorService.getVendorById(99));
    }

    @Test
    void createVendor_createsAddressVendorAndBranch() {
        VendorRequest req = VendorRequest.builder()
                .vendorName("Sona Jewelers")
                .totalGoldQuantity(BigDecimal.valueOf(500))
                .currentGoldPrice(BigDecimal.valueOf(6400))
                .street("123 Main St")
                .city("Mumbai")
                .state("Maharashtra")
                .country("India")
                .build();

        when(addressRepository.findFirstByStreetIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndPostalCodeIsNullAndCountryIgnoreCase(
                any(), any(), any(), any())).thenReturn(Optional.empty());
        when(addressRepository.save(any(Address.class))).thenReturn(Address.builder().addressId(1).build());
        when(vendorMapper.toEntity(req)).thenReturn(sampleVendor);
        when(vendorRepository.save(any(Vendor.class))).thenReturn(sampleVendor);
        when(vendorBranchRepository.save(any(VendorBranch.class))).thenReturn(new VendorBranch());
        when(vendorMapper.toResponse(sampleVendor)).thenReturn(sampleResponse);

        VendorResponse created = vendorService.createVendor(req);

        assertEquals("Sona Jewelers", created.getVendorName());
        verify(vendorBranchRepository, times(1)).save(any(VendorBranch.class));
    }
}