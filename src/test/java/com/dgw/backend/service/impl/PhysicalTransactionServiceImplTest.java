package com.dgw.backend.service.impl;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.TransactionHistoryResponse;
import com.dgw.backend.entity.TransactionHistory;
import com.dgw.backend.mapper.TransactionHistoryMapper;
import com.dgw.backend.repository.TransactionHistoryRepository;
import com.dgw.backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionHistoryServiceImplTest {

    @Mock private TransactionHistoryRepository repository;
    @Mock private UserRepository userRepository;
    @Mock private TransactionHistoryMapper mapper;

    @InjectMocks private TransactionHistoryServiceImpl service;

    @Test
    void getByUserId_returnsPage() {
        PageRequest pageable = PageRequest.of(0, 10);
        TransactionHistory item = TransactionHistory.builder().transactionId(1).build();
        TransactionHistoryResponse resp = TransactionHistoryResponse.builder().transactionId(1).transactionType("Buy").build();

        when(userRepository.existsById(1)).thenReturn(true);
        when(repository.findByUserUserId(1, pageable)).thenReturn(new PageImpl<>(List.of(item)));
        when(mapper.toResponse(item)).thenReturn(resp);

        PagedResponse<TransactionHistoryResponse> res = service.getByUserId(1, pageable);
        assertEquals("Buy", res.getContent().get(0).getTransactionType());
    }
}