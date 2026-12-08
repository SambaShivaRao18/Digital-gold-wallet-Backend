package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.PaymentResponse;
import com.dgw.backend.service.PaymentService;
import com.dgw.backend.util.PaginationUtil;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/users/{userId}/payments")
public class PaymentRestController {

    private final PaymentService service;

    public PaymentRestController(PaymentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<PagedResponse<PaymentResponse>> getByUser(
            @PathVariable Integer userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PaginationUtil.createPageable(
                page, size, "paymentId", Set.of("paymentId", "amount", "createdAt"), Sort.Direction.DESC
        );
        return ResponseEntity.ok(service.getByUserId(userId, pageable));
    }
}