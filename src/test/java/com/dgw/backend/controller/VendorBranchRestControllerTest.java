package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorBranchResponse;
import com.dgw.backend.service.VendorBranchService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VendorBranchRestController.class)
class VendorBranchRestControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockitoBean private VendorBranchService vendorBranchService;

    @Test
    void getBranchesByVendor_returnsOk() throws Exception {
        VendorBranchResponse b = VendorBranchResponse.builder()
                .branchId(1)
                .vendorName("Sona Jewelers")
                .city("Mumbai")
                .quantity(BigDecimal.valueOf(500))
                .build();
        PagedResponse<VendorBranchResponse> paged = PagedResponse.<VendorBranchResponse>builder()
                .content(List.of(b))
                .page(0)
                .size(10)
                .totalElements(1)
                .totalPages(1)
                .first(true)
                .last(true)
                .build();

        when(vendorBranchService.getBranchesByVendorId(eq(1), any())).thenReturn(paged);

        mockMvc.perform(get("/api/vendors/1/branches"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].city").value("Mumbai"));
    }
}