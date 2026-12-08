package com.dgw.backend.controller;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.UserResponse;
import com.dgw.backend.service.UserService;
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

@WebMvcTest(UserRestController.class)
class UserRestControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockitoBean private UserService userService;

    @Test
    void getUsers_returnsOk() throws Exception {
        UserResponse u = UserResponse.builder().userId(1).name("Aman Gupta").email("aman.gupta@example.in").build();
        PagedResponse<UserResponse> paged = PagedResponse.<UserResponse>builder()
                .content(List.of(u))
                .page(0)
                .size(10)
                .totalElements(1)
                .totalPages(1)
                .first(true)
                .last(true)
                .build();

        when(userService.searchUsers(eq(""), any())).thenReturn(paged);

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Aman Gupta"));
    }
}