package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.PhysicalTransactionResponse;
import com.dgw.backend.service.PhysicalTransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PhysicalTransactionRestController.class)
class PhysicalTransactionRestControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockitoBean private PhysicalTransactionService service;

    @Test
    void getByUser_returnsOk() throws Exception {
        PagedResponse<PhysicalTransactionResponse> paged = PagedResponse.<PhysicalTransactionResponse>builder()
                .content(List.of(PhysicalTransactionResponse.builder().transactionId(1).vendorName("Sona Jewelers").build()))
                .page(0).size(10).totalElements(1).totalPages(1).first(true).last(true).build();

        when(service.getByUserId(eq(1), any())).thenReturn(paged);

        mockMvc.perform(get("/api/users/1/physical-transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].vendorName").value("Sona Jewelers"));
    }
}