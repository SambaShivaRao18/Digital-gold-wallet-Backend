package com.dgw.backend.service;

import com.dgw.backend.dto.request.VendorRequest;
import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorResponse;

public interface VendorService {
    PagedResponse<VendorResponse> getAllVendors(String keyword, int page, int size);
    VendorResponse getVendorById(Integer vendorId);
    VendorResponse createVendor(VendorRequest request);
    VendorResponse updateVendor(Integer vendorId, VendorRequest request);
}