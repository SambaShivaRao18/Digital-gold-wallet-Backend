package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.PhysicalTransactionResponse;
import com.dgw.backend.service.PhysicalTransactionService;
import com.dgw.backend.util.PaginationUtil;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/users/{userId}/physical-transactions")
public class PhysicalTransactionRestController {

    private final PhysicalTransactionService service;

    public PhysicalTransactionRestController(PhysicalTransactionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<PagedResponse<PhysicalTransactionResponse>> getByUser(
            @PathVariable Integer userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PaginationUtil.createPageable(
                page, size, "transactionId", Set.of("transactionId", "quantity", "createdAt"), Sort.Direction.DESC
        );
        return ResponseEntity.ok(service.getByUserId(userId, pageable));
    }
}