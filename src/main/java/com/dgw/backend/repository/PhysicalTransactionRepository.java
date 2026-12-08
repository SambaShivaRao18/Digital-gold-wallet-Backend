package com.dgw.backend.repository;

import com.dgw.backend.entity.PhysicalGoldTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhysicalTransactionRepository extends JpaRepository<PhysicalGoldTransaction, Integer> {

    @EntityGraph(attributePaths = {"user", "branch", "branch.vendor", "branch.address", "deliveryAddress"})
    Page<PhysicalGoldTransaction> findByUserUserId(Integer userId, Pageable pageable);
}