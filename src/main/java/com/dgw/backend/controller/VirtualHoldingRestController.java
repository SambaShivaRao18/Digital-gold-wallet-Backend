package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VirtualHoldingResponse;
import com.dgw.backend.service.VirtualHoldingService;
import com.dgw.backend.util.PaginationUtil;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/users/{userId}/virtual-holdings")
public class VirtualHoldingRestController {

    private final VirtualHoldingService service;

    public VirtualHoldingRestController(VirtualHoldingService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<PagedResponse<VirtualHoldingResponse>> getByUser(
            @PathVariable Integer userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PaginationUtil.createPageable(
                page, size, "holdingId", Set.of("holdingId", "quantity", "createdAt"), Sort.Direction.DESC
        );
        return ResponseEntity.ok(service.getByUserId(userId, pageable));
    }
}