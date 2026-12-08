package com.dgw.backend.service.impl;

import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.UserResponse;
import com.dgw.backend.entity.User;
import com.dgw.backend.exception.ResourceNotFoundException;
import com.dgw.backend.mapper.UserMapper;
import com.dgw.backend.repository.AddressRepository;
import com.dgw.backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock private UserRepository userRepository;
    @Mock private AddressRepository addressRepository;
    @Mock private UserMapper userMapper;

    @InjectMocks private UserServiceImpl userService;

    @Test
    void searchUsers_emptyKeyword_callsFindAll() {
        PageRequest pageable = PageRequest.of(0, 10);
        User u = User.builder().userId(1).name("Aman Gupta").build();
        UserResponse r = UserResponse.builder().userId(1).name("Aman Gupta").build();

        when(userRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(u)));
        when(userMapper.toResponse(u)).thenReturn(r);

        PagedResponse<UserResponse> page = userService.searchUsers("", pageable);
        assertEquals(1, page.getContent().size());
    }

    @Test
    void getUserById_missing_throws() {
        when(userRepository.findByUserId(77)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> userService.getUserById(77));
    }
}