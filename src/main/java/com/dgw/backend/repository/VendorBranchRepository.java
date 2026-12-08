package com.dgw.backend.repository;

import com.dgw.backend.entity.VendorBranch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VendorBranchRepository extends JpaRepository<VendorBranch, Integer> {

    @EntityGraph(attributePaths = {"vendor", "address"})
    Page<VendorBranch> findByVendorVendorId(Integer vendorId, Pageable pageable);

    @EntityGraph(attributePaths = {"vendor", "address"})
    Optional<VendorBranch> findByBranchId(Integer branchId);
}