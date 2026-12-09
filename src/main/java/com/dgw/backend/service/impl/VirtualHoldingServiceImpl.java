package com.dgw.backend.service.impl;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VirtualHoldingResponse;
import com.dgw.backend.exception.ResourceNotFoundException;
import com.dgw.backend.mapper.VirtualHoldingMapper;
import com.dgw.backend.repository.UserRepository;
import com.dgw.backend.repository.VirtualHoldingRepository;
import com.dgw.backend.service.VirtualHoldingService;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class VirtualHoldingServiceImpl implements VirtualHoldingService {

    private final VirtualHoldingRepository repository;
    private final UserRepository userRepository;
    private final VirtualHoldingMapper mapper;

    public VirtualHoldingServiceImpl(
            VirtualHoldingRepository repository,
            UserRepository userRepository,
            VirtualHoldingMapper mapper
    ) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Override
    public PagedResponse<VirtualHoldingResponse> getByUserId(Integer userId, Pageable pageable) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with ID: " + userId);
        }
        return PagedResponse.fromPage(
                repository.findByUserUserId(userId, pageable).map(mapper::toResponse)
        );
    }
}