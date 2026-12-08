package com.dgw.backend.repository;

import com.dgw.backend.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Integer> {

    @EntityGraph(attributePaths = {"user", "branch", "branch.vendor", "branch.address"})
    Page<TransactionHistory> findByUserUserId(Integer userId, Pageable pageable);
}