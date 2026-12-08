package com.dgw.backend.service;

import com.dgw.backend.dto.request.VendorBranchRequest;
import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorBranchResponse;
import org.springframework.data.domain.Pageable;

public interface VendorBranchService {
    PagedResponse<VendorBranchResponse> getBranchesByVendorId(Integer vendorId, Pageable pageable);
    VendorBranchResponse getBranchById(Integer branchId);
    VendorBranchResponse createBranch(VendorBranchRequest request);
}