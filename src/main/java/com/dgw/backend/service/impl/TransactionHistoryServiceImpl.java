package com.dgw.backend.service.impl;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.TransactionHistoryResponse;
import com.dgw.backend.exception.ResourceNotFoundException;
import com.dgw.backend.mapper.TransactionHistoryMapper;
import com.dgw.backend.repository.TransactionHistoryRepository;
import com.dgw.backend.repository.UserRepository;
import com.dgw.backend.service.TransactionHistoryService;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class TransactionHistoryServiceImpl implements TransactionHistoryService {

    private final TransactionHistoryRepository repository;
    private final UserRepository userRepository;
    private final TransactionHistoryMapper mapper;

    public TransactionHistoryServiceImpl(
            TransactionHistoryRepository repository,
            UserRepository userRepository,
            TransactionHistoryMapper mapper
    ) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Override
    public PagedResponse<TransactionHistoryResponse> getByUserId(Integer userId, Pageable pageable) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with ID: " + userId);
        }
        return PagedResponse.fromPage(
                repository.findByUserUserId(userId, pageable).map(mapper::toResponse)
        );
    }
}