package com.dgw.backend.service.impl;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.PhysicalTransactionResponse;
import com.dgw.backend.exception.ResourceNotFoundException;
import com.dgw.backend.mapper.PhysicalTransactionMapper;
import com.dgw.backend.repository.PhysicalTransactionRepository;
import com.dgw.backend.repository.UserRepository;
import com.dgw.backend.service.PhysicalTransactionService;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PhysicalTransactionServiceImpl implements PhysicalTransactionService {

    private final PhysicalTransactionRepository repository;
    private final UserRepository userRepository;
    private final PhysicalTransactionMapper mapper;

    public PhysicalTransactionServiceImpl(
            PhysicalTransactionRepository repository,
            UserRepository userRepository,
            PhysicalTransactionMapper mapper
    ) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Override
    public PagedResponse<PhysicalTransactionResponse> getByUserId(Integer userId, Pageable pageable) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with ID: " + userId);
        }
        return PagedResponse.fromPage(
                repository.findByUserUserId(userId, pageable).map(mapper::toResponse)
        );
    }
}