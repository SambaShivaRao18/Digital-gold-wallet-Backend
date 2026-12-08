package com.dgw.backend.mapper;

import com.dgw.backend.dto.request.VendorRequest;
import com.dgw.backend.dto.response.VendorResponse;
import com.dgw.backend.entity.Vendor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class VendorMapper {

    public Vendor toEntity(VendorRequest request) {
        return Vendor.builder()
                .vendorName(request.getVendorName().trim())
                .description(request.getDescription())
                .contactPersonName(request.getContactPersonName())
                .contactEmail(request.getContactEmail())
                .contactPhone(request.getContactPhone())
                .websiteUrl(normalizeWebsiteUrl(request.getWebsiteUrl()))
                .totalGoldQuantity(request.getTotalGoldQuantity())
                .currentGoldPrice(request.getCurrentGoldPrice())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public void updateEntity(Vendor vendor, VendorRequest request) {
        vendor.setVendorName(request.getVendorName().trim());
        vendor.setDescription(request.getDescription());
        vendor.setContactPersonName(request.getContactPersonName());
        vendor.setContactEmail(request.getContactEmail());
        vendor.setContactPhone(request.getContactPhone());
        vendor.setWebsiteUrl(normalizeWebsiteUrl(request.getWebsiteUrl()));
        vendor.setTotalGoldQuantity(request.getTotalGoldQuantity());
        vendor.setCurrentGoldPrice(request.getCurrentGoldPrice());
    }

    public VendorResponse toResponse(Vendor vendor) {
        return VendorResponse.builder()
                .vendorId(vendor.getVendorId())
                .vendorName(vendor.getVendorName())
                .description(vendor.getDescription())
                .contactPersonName(vendor.getContactPersonName())
                .contactEmail(vendor.getContactEmail())
                .contactPhone(vendor.getContactPhone())
                .websiteUrl(vendor.getWebsiteUrl())
                .totalGoldQuantity(vendor.getTotalGoldQuantity())
                .currentGoldPrice(vendor.getCurrentGoldPrice())
                .createdAt(vendor.getCreatedAt())
                .build();
    }

    private String normalizeWebsiteUrl(String websiteUrl) {
        if (websiteUrl == null || websiteUrl.isBlank()) {
            return null;
        }
        String url = websiteUrl.trim();
        if (!url.matches("(?i)^https?://.*")) {
            url = "https://" + url;
        }
        return url;
    }
}