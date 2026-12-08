package com.dgw.backend.controller;

import com.dgw.backend.dto.request.VendorBranchRequest;
import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorBranchResponse;
import com.dgw.backend.service.VendorBranchService;
import com.dgw.backend.util.PaginationUtil;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/vendors/{vendorId}/branches")
public class VendorBranchRestController {

    private final VendorBranchService vendorBranchService;

    public VendorBranchRestController(VendorBranchService vendorBranchService) {
        this.vendorBranchService = vendorBranchService;
    }

    @GetMapping
    public ResponseEntity<PagedResponse<VendorBranchResponse>> getBranchesByVendor(
            @PathVariable Integer vendorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PaginationUtil.createPageable(
                page, size, "branchId", Set.of("branchId", "quantity", "createdAt"), Sort.Direction.ASC
        );
        return ResponseEntity.ok(vendorBranchService.getBranchesByVendorId(vendorId, pageable));
    }

    @PostMapping
    public ResponseEntity<VendorBranchResponse> createBranch(
            @PathVariable Integer vendorId,
            @Valid @RequestBody VendorBranchRequest request
    ) {
        request.setVendorId(vendorId);
        return ResponseEntity.status(HttpStatus.CREATED).body(vendorBranchService.createBranch(request));
    }
}