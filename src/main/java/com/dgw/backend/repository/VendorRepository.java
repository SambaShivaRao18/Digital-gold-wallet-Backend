package com.dgw.backend.repository;

import com.dgw.backend.entity.Vendor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendorRepository extends JpaRepository<Vendor, Integer> {

    Page<Vendor> findByVendorNameContainingIgnoreCaseOrContactPersonNameContainingIgnoreCaseOrContactEmailContainingIgnoreCaseOrContactPhoneContaining(
            String vendorName,
            String contactPersonName,
            String contactEmail,
            String contactPhone,
            Pageable pageable
    );
}