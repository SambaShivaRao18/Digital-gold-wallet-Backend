package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.TransactionHistoryResponse;
import com.dgw.backend.service.TransactionHistoryService;
import com.dgw.backend.util.PaginationUtil;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/users/{userId}/transaction-history")
public class TransactionHistoryRestController {

    private final TransactionHistoryService service;

    public TransactionHistoryRestController(TransactionHistoryService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<PagedResponse<TransactionHistoryResponse>> getByUser(
            @PathVariable Integer userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PaginationUtil.createPageable(
                page, size, "transactionId", Set.of("transactionId", "amount", "quantity", "createdAt"), Sort.Direction.DESC
        );
        return ResponseEntity.ok(service.getByUserId(userId, pageable));
    }
}