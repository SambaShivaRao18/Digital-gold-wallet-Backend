package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.VendorResponse;
import com.dgw.backend.service.VendorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VendorRestController.class)
class VendorRestControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockitoBean private VendorService vendorService;

    @Test
    void getAllVendors_returnsOk() throws Exception {
        VendorResponse v = VendorResponse.builder()
                .vendorId(1)
                .vendorName("Sona Jewelers")
                .totalGoldQuantity(BigDecimal.valueOf(1000))
                .currentGoldPrice(BigDecimal.valueOf(6400))
                .build();
        PagedResponse<VendorResponse> paged = PagedResponse.<VendorResponse>builder()
                .content(List.of(v))
                .page(0)
                .size(10)
                .totalElements(1)
                .totalPages(1)
                .first(true)
                .last(true)
                .build();

        when(vendorService.getAllVendors("", 0, 10)).thenReturn(paged);

        mockMvc.perform(get("/api/vendors"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].vendorName").value("Sona Jewelers"));
    }
}