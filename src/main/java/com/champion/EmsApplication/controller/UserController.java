package com.champion.EmsApplication.controller;

import com.champion.EmsApplication.dto.request.UserRequestDto;
import com.champion.EmsApplication.dto.response.UserResponseDto;
import com.champion.EmsApplication.service.UserService;
import com.champion.EmsApplication.until.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(
            UserService userService) {

        this.userService = userService;
    }

    @PostMapping
    public ApiResponse<UserResponseDto> createUser(
            @Valid @RequestBody UserRequestDto request) {

        return new ApiResponse<>(
                true,
                "User created successfully",
                userService.createUser(request)
        );
    }

    @GetMapping
    public ApiResponse<List<UserResponseDto>>
    getAllUsers() {

        return new ApiResponse<>(
                true,
                "Users fetched successfully",
                userService.getAllUsers()
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponseDto>
    getUserById(
            @PathVariable Long id) {

        return new ApiResponse<>(
                true,
                "User fetched successfully",
                userService.getUserById(id)
        );
    }

    @PutMapping("/{id}/role")
    public ApiResponse<UserResponseDto>
    updateRole(
            @PathVariable Long id,
            @RequestParam String role) {

        return new ApiResponse<>(
                true,
                "User role updated successfully",
                userService.updateRole(
                        id,
                        role
                )
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);

        return new ApiResponse<>(
                true,
                "User deleted successfully",
                null
        );
    }
}