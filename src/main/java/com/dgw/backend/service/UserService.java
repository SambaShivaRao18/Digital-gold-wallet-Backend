package com.dgw.backend.service;

import com.dgw.backend.dto.request.UserRequest;
import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.UserResponse;
import org.springframework.data.domain.Pageable;

public interface UserService {
    PagedResponse<UserResponse> searchUsers(String keyword, Pageable pageable);
    UserResponse getUserById(Integer userId);
    UserResponse createUser(UserRequest request);
    UserResponse updateUser(Integer userId, UserRequest request);
}