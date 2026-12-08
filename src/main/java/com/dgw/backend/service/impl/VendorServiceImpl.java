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
import com.dgw.backend.service.VendorService;
import com.dgw.backend.util.PaginationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Service
@Transactional
public class VendorServiceImpl implements VendorService {

    private final VendorRepository vendorRepository;
    private final VendorBranchRepository vendorBranchRepository;
    private final AddressRepository addressRepository;
    private final VendorMapper vendorMapper;

    public VendorServiceImpl(
            VendorRepository vendorRepository,
            VendorBranchRepository vendorBranchRepository,
            AddressRepository addressRepository,
            VendorMapper vendorMapper
    ) {
        this.vendorRepository = vendorRepository;
        this.vendorBranchRepository = vendorBranchRepository;
        this.addressRepository = addressRepository;
        this.vendorMapper = vendorMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public PagedResponse<VendorResponse> getAllVendors(String keyword, int page, int size) {
        Pageable pageable = PaginationUtil.createPageable(
                page,
                size,
                "vendorName",
                Set.of("vendorName"),
                Sort.Direction.ASC
        );
        Page<Vendor> vendors;
        if (keyword == null || keyword.isBlank()) {
            vendors = vendorRepository.findAll(pageable);
        } else {
            String searchKeyword = keyword.trim();
            vendors = vendorRepository.findByVendorNameContainingIgnoreCaseOrContactPersonNameContainingIgnoreCaseOrContactEmailContainingIgnoreCaseOrContactPhoneContaining(
                    searchKeyword,
                    searchKeyword,
                    searchKeyword,
                    searchKeyword,
                    pageable
            );
        }
        return PagedResponse.fromPage(vendors.map(vendorMapper::toResponse));
    }

    @Override
    @Transactional(readOnly = true)
    public VendorResponse getVendorById(Integer vendorId) {
        Vendor vendor = findVendor(vendorId);
        return vendorMapper.toResponse(vendor);
    }

    @Override
    public VendorResponse createVendor(VendorRequest request) {
        String street = normalizeRequired(request.getStreet(), "Street");
        String city = normalizeRequired(request.getCity(), "City");
        String state = normalizeRequired(request.getState(), "State");
        String country = normalizeRequired(request.getCountry(), "Country");
        String postalCode = normalizeOptional(request.getPostalCode());

        var existing = (postalCode == null)
                ? addressRepository.findFirstByStreetIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndPostalCodeIsNullAndCountryIgnoreCase(
                street, city, state, country)
                : addressRepository.findFirstByStreetIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndPostalCodeIgnoreCaseAndCountryIgnoreCase(
                street, city, state, postalCode, country);

        Address address = existing.orElseGet(() -> addressRepository.save(Address.builder()
                .street(street)
                .city(city)
                .state(state)
                .postalCode(postalCode)
                .country(country)
                .build()));

        Vendor vendor = vendorMapper.toEntity(request);
        Vendor savedVendor = vendorRepository.save(vendor);

        VendorBranch branch = VendorBranch.builder()
                .vendor(savedVendor)
                .address(address)
                .quantity(BigDecimal.ZERO)
                .createdAt(LocalDateTime.now())
                .build();
        vendorBranchRepository.save(branch);

        return vendorMapper.toResponse(savedVendor);
    }

    @Override
    public VendorResponse updateVendor(Integer vendorId, VendorRequest request) {
        Vendor vendor = findVendor(vendorId);
        vendorMapper.updateEntity(vendor, request);
        Vendor updatedVendor = vendorRepository.save(vendor);
        return vendorMapper.toResponse(updatedVendor);
    }


    private Vendor findVendor(Integer vendorId) {
        return vendorRepository.findById(vendorId)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with ID: " + vendorId));
    }

    private String normalizeRequired(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
        return value.trim();
    }

    private String normalizeOptional(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}