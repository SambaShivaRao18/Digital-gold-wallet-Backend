package com.dgw.backend.mapper;

import com.dgw.backend.dto.response.VirtualHoldingResponse;
import com.dgw.backend.entity.Address;
import com.dgw.backend.entity.User;
import com.dgw.backend.entity.VendorBranch;
import com.dgw.backend.entity.VirtualGoldHolding;
import org.springframework.stereotype.Component;

@Component
public class VirtualHoldingMapper {

    public VirtualHoldingResponse toResponse(VirtualGoldHolding holding) {
        User user = holding.getUser();
        VendorBranch branch = holding.getBranch();
        Address branchAddr = branch != null ? branch.getAddress() : null;
        String vendorName = (branch != null && branch.getVendor() != null)
                ? branch.getVendor().getVendorName()
                : null;

        return VirtualHoldingResponse.builder()
                .holdingId(holding.getHoldingId())
                .userId(user != null ? user.getUserId() : null)
                .date(holding.getCreatedAt())
                .vendorName(vendorName)
                .branchStreet(branchAddr != null ? branchAddr.getStreet() : null)
                .branchCity(branchAddr != null ? branchAddr.getCity() : null)
                .branchState(branchAddr != null ? branchAddr.getState() : null)
                .quantity(holding.getQuantity())
                .build();
    }
}