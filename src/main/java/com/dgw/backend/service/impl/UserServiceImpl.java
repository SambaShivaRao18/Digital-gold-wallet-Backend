package com.dgw.backend.service.impl;

import com.dgw.backend.dto.request.UserRequest;
import com.dgw.backend.dto.response.PagedResponse;
import com.dgw.backend.dto.response.UserResponse;
import com.dgw.backend.entity.Address;
import com.dgw.backend.entity.User;
import com.dgw.backend.exception.InvalidRequestException;
import com.dgw.backend.exception.ResourceNotFoundException;
import com.dgw.backend.mapper.UserMapper;
import com.dgw.backend.repository.AddressRepository;
import com.dgw.backend.repository.UserRepository;
import com.dgw.backend.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(
            UserRepository userRepository,
            AddressRepository addressRepository,
            UserMapper userMapper
    ) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public PagedResponse<UserResponse> searchUsers(String keyword, Pageable pageable) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        Page<User> usersPage = normalizedKeyword.isEmpty()
                ? userRepository.findAll(pageable)
                : userRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrAddressCityContainingIgnoreCaseOrAddressStateContainingIgnoreCase(
                normalizedKeyword,
                normalizedKeyword,
                normalizedKeyword,
                normalizedKeyword,
                pageable
        );
        return PagedResponse.fromPage(usersPage.map(userMapper::toResponse));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Integer userId) {
        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        String email = request.getEmail().trim();
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new InvalidRequestException("A user with this email already exists");
        }
        Address address = resolveAddress(
                request.getStreet(),
                request.getCity(),
                request.getState(),
                request.getPostalCode(),
                request.getCountry()
        );
        User user = userMapper.toEntity(request, address);
        user.setBalance(BigDecimal.ZERO);
        user.setCreatedAt(LocalDateTime.now());
        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse updateUser(Integer userId, UserRequest request) {
        User user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        String email = request.getEmail().trim();
        if (userRepository.existsByEmailIgnoreCaseAndUserIdNot(email, userId)) {
            throw new InvalidRequestException("Another user already uses this email");
        }
        Address address = resolveAddress(
                request.getStreet(),
                request.getCity(),
                request.getState(),
                request.getPostalCode(),
                request.getCountry()
        );
        userMapper.updateEntity(user, request, address);
        User updatedUser = userRepository.save(user);
        return userMapper.toResponse(updatedUser);
    }


    private Address resolveAddress(String rawStreet, String rawCity, String rawState, String rawPostal, String rawCountry) {
        String street = rawStreet.trim();
        String city = rawCity.trim();
        String state = rawState.trim();
        String country = rawCountry.trim();
        String postalCode = (rawPostal == null || rawPostal.isBlank()) ? null : rawPostal.trim();

        var existing = (postalCode == null)
                ? addressRepository.findFirstByStreetIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndPostalCodeIsNullAndCountryIgnoreCase(
                street, city, state, country)
                : addressRepository.findFirstByStreetIgnoreCaseAndCityIgnoreCaseAndStateIgnoreCaseAndPostalCodeIgnoreCaseAndCountryIgnoreCase(
                street, city, state, postalCode, country);

        return existing.orElseGet(() -> addressRepository.save(Address.builder()
                .street(street)
                .city(city)
                .state(state)
                .postalCode(postalCode)
                .country(country)
                .build()));
    }
}