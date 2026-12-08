package com.dgw.backend.mapper;

import com.dgw.backend.dto.response.VendorBranchResponse;
import com.dgw.backend.entity.Address;
import com.dgw.backend.entity.Vendor;
import com.dgw.backend.entity.VendorBranch;
import org.springframework.stereotype.Component;

@Component
public class VendorBranchMapper {

    public VendorBranchResponse toResponse(VendorBranch branch) {
        Vendor vendor = branch.getVendor();
        Address address = branch.getAddress();
        return VendorBranchResponse.builder()
                .branchId(branch.getBranchId())
                .vendorId(vendor != null ? vendor.getVendorId() : null)
                .vendorName(vendor != null ? vendor.getVendorName() : null)
                .quantity(branch.getQuantity())
                .street(address != null ? address.getStreet() : null)
                .city(address != null ? address.getCity() : null)
                .state(address != null ? address.getState() : null)
                .postalCode(address != null ? address.getPostalCode() : null)
                .country(address != null ? address.getCountry() : null)
                .createdAt(branch.getCreatedAt())
                .build();
    }
}