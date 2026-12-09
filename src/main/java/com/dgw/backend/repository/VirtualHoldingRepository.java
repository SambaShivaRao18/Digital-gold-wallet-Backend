package com.dgw.backend.repository;

import com.dgw.backend.entity.VirtualGoldHolding;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirtualHoldingRepository extends JpaRepository<VirtualGoldHolding, Integer> {

    @EntityGraph(attributePaths = {"user", "branch", "branch.vendor", "branch.address"})
    Page<VirtualGoldHolding> findByUserUserId(Integer userId, Pageable pageable);
}