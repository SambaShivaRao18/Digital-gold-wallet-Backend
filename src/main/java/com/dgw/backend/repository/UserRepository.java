package com.dgw.backend.repository;

import com.dgw.backend.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndUserIdNot(String email, Integer userId);

    @Override
    @EntityGraph(attributePaths = {"address"})
    Page<User> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"address"})
    Page<User> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrAddressCityContainingIgnoreCaseOrAddressStateContainingIgnoreCase(
            String name,
            String email,
            String city,
            String state,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {"address"})
    Optional<User> findByUserId(Integer userId);
}