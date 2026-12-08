package com.dgw.backend.mapper;

import com.dgw.backend.dto.response.PhysicalTransactionResponse;
import com.dgw.backend.entity.Address;
import com.dgw.backend.entity.PhysicalGoldTransaction;
import com.dgw.backend.entity.User;
import com.dgw.backend.entity.VendorBranch;
import org.springframework.stereotype.Component;

@Component
public class PhysicalTransactionMapper {

    public PhysicalTransactionResponse toResponse(PhysicalGoldTransaction tx) {
        User user = tx.getUser();
        VendorBranch branch = tx.getBranch();
        Address delivery = tx.getDeliveryAddress();
        Address branchAddr = branch != null ? branch.getAddress() : null;
        String vendorName = (branch != null && branch.getVendor() != null)
                ? branch.getVendor().getVendorName()
                : null;

        return PhysicalTransactionResponse.builder()
                .transactionId(tx.getTransactionId())
                .userId(user != null ? user.getUserId() : null)
                .dateOfDelivery(tx.getCreatedAt())
                .quantity(tx.getQuantity())
                .deliveryStreet(delivery != null ? delivery.getStreet() : null)
                .deliveryCity(delivery != null ? delivery.getCity() : null)
                .deliveryState(delivery != null ? delivery.getState() : null)
                .deliveryPostalCode(delivery != null ? delivery.getPostalCode() : null)
                .deliveryCountry(delivery != null ? delivery.getCountry() : null)
                .vendorName(vendorName)
                .branchStreet(branchAddr != null ? branchAddr.getStreet() : null)
                .branchCity(branchAddr != null ? branchAddr.getCity() : null)
                .branchState(branchAddr != null ? branchAddr.getState() : null)
                .build();
    }
}