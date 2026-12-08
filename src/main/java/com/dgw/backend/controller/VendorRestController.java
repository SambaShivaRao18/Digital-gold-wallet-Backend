package com.dgw.backend.controller;

import com.dgw.backend.dto.request.VendorRequest;
import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorResponse;
import com.dgw.backend.service.VendorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendors")
public class VendorRestController {

    private final VendorService vendorService;

    public VendorRestController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @GetMapping
    public ResponseEntity<PagedResponse<VendorResponse>> getAllVendors(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(vendorService.getAllVendors(keyword, page, size));
    }

    @GetMapping("/{vendorId}")
    public ResponseEntity<VendorResponse> getVendorById(@PathVariable Integer vendorId) {
        return ResponseEntity.ok(vendorService.getVendorById(vendorId));
    }

    @PostMapping
    public ResponseEntity<VendorResponse> createVendor(@Valid @RequestBody VendorRequest vendorRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vendorService.createVendor(vendorRequest));
    }

    @PutMapping("/{vendorId}")
    public ResponseEntity<VendorResponse> updateVendor(
            @PathVariable Integer vendorId,
            @Valid @RequestBody VendorRequest vendorRequest
    ) {
        return ResponseEntity.ok(vendorService.updateVendor(vendorId, vendorRequest));
    }
}