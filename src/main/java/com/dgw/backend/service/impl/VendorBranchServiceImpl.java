package com.dgw.backend.service.impl;

import com.dgw.backend.dto.request.VendorBranchRequest;
import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorBranchResponse;
import com.dgw.backend.entity.Address;
import com.dgw.backend.entity.Vendor;
import com.dgw.backend.entity.VendorBranch;
import com.dgw.backend.exception.ResourceNotFoundException;
import com.dgw.backend.mapper.VendorBranchMapper;
import com.dgw.backend.repository.AddressRepository;
import com.dgw.backend.repository.VendorBranchRepository;
import com.dgw.backend.repository.VendorRepository;
import com.dgw.backend.service.VendorBranchService;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class VendorBranchServiceImpl implements VendorBranchService {

    private final VendorBranchRepository vendorBranchRepository;
    private final VendorRepository vendorRepository;
    private final AddressRepository addressRepository;
    private final VendorBranchMapper vendorBranchMapper;

    public VendorBranchServiceImpl(
            VendorBranchRepository vendorBranchRepository,
            VendorRepository vendorRepository,
            AddressRepository addressRepository,
            VendorBranchMapper vendorBranchMapper
    ) {
        this.vendorBranchRepository = vendorBranchRepository;
        this.vendorRepository = vendorRepository;
        this.addressRepository = addressRepository;
        this.vendorBranchMapper = vendorBranchMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public PagedResponse<VendorBranchResponse> getBranchesByVendorId(Integer vendorId, Pageable pageable) {
        if (!vendorRepository.existsById(vendorId)) {
            throw new ResourceNotFoundException("Vendor not found with ID: " + vendorId);
        }
        return PagedResponse.fromPage(
                vendorBranchRepository.findByVendorVendorId(vendorId, pageable)
                        .map(vendorBranchMapper::toResponse)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public VendorBranchResponse getBranchById(Integer branchId) {
        VendorBranch branch = vendorBranchRepository.findByBranchId(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with ID: " + branchId));
        return vendorBranchMapper.toResponse(branch);
    }

    @Override
    public VendorBranchResponse createBranch(VendorBranchRequest request) {
        Vendor vendor = vendorRepository.findById(request.getVendorId())
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with ID: " + request.getVendorId()));

        String street = request.getStreet().trim();
        String city = request.getCity().trim();
        String state = request.getState().trim();
        String country = request.getCountry().trim();
        String postalCode = (request.getPostalCode() == null || request.getPostalCode().isBlank())
                ? null
                : request.getPostalCode().trim();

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

        VendorBranch saved = vendorBranchRepository.save(VendorBranch.builder()
                .vendor(vendor)
                .address(address)
                .quantity(request.getQuantity())
                .createdAt(LocalDateTime.now())
                .build());

        return vendorBranchMapper.toResponse(saved);
    }
}