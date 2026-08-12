package com.champion.EmsApplication.service;

import com.champion.EmsApplication.dto.request.UserRequestDto;
import com.champion.EmsApplication.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto createUser(
            UserRequestDto request);

    List<UserResponseDto> getAllUsers();

    UserResponseDto getUserById(Long id);

    UserResponseDto updateRole(
            Long id,
            String role);

    void deleteUser(Long id);
}