package com.dgw.backend.mapper;

import com.dgw.backend.dto.response.TransactionHistoryResponse;
import com.dgw.backend.entity.Address;
import com.dgw.backend.entity.TransactionHistory;
import com.dgw.backend.entity.User;
import com.dgw.backend.entity.VendorBranch;
import org.springframework.stereotype.Component;

@Component
public class TransactionHistoryMapper {

    public TransactionHistoryResponse toResponse(TransactionHistory history) {
        User user = history.getUser();
        VendorBranch branch = history.getBranch();
        Address branchAddr = branch != null ? branch.getAddress() : null;
        String vendorName = (branch != null && branch.getVendor() != null)
                ? branch.getVendor().getVendorName()
                : null;

        return TransactionHistoryResponse.builder()
                .transactionId(history.getTransactionId())
                .userId(user != null ? user.getUserId() : null)
                .date(history.getCreatedAt())
                .quantity(history.getQuantity())
                .amount(history.getAmount())
                .transactionType(history.getTransactionType())
                .transactionStatus(history.getTransactionStatus())
                .vendorName(vendorName)
                .branchStreet(branchAddr != null ? branchAddr.getStreet() : null)
                .branchCity(branchAddr != null ? branchAddr.getCity() : null)
                .branchState(branchAddr != null ? branchAddr.getState() : null)
                .build();
    }
}