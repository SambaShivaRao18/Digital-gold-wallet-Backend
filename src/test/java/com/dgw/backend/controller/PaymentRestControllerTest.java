package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.PaymentResponse;
import com.dgw.backend.service.PaymentService;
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

@WebMvcTest(PaymentRestController.class)
class PaymentRestControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockitoBean private PaymentService service;

    @Test
    void getByUser_returnsOk() throws Exception {
        PagedResponse<PaymentResponse> paged = PagedResponse.<PaymentResponse>builder()
                .content(List.of(PaymentResponse.builder().paymentId(1).paymentMethod("Google Pay").build()))
                .page(0).size(10).totalElements(1).totalPages(1).first(true).last(true).build();

        when(service.getByUserId(eq(1), any())).thenReturn(paged);

        mockMvc.perform(get("/api/users/1/payments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].paymentMethod").value("Google Pay"));
    }
}