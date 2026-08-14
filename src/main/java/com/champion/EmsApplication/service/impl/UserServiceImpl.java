package com.champion.EmsApplication.service.impl;

import com.champion.EmsApplication.dto.request.UserRequestDto;
import com.champion.EmsApplication.dto.response.UserResponseDto;
import com.champion.EmsApplication.entity.User;
import com.champion.EmsApplication.exception.ResourceNotFoundException;
import com.champion.EmsApplication.mapper.UserMapper;
import com.champion.EmsApplication.repository.UserRepository;
import com.champion.EmsApplication.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            UserMapper userMapper,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponseDto createUser(
            UserRequestDto request) {

        User user = User.builder()
                .username(request.getUsername())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role(request.getRole())
                .build();

        User savedUser =
                userRepository.save(user);

        return userMapper.toResponseDto(
                savedUser
        );
    }

    @Override
    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDto getUserById(
            Long id) {

        User user =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "User Not Found with id: "
                                                + id
                                ));

        return userMapper.toResponseDto(user);
    }

    @Override
    public UserResponseDto updateRole(
            Long id,
            String role) {

        User user =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "User Not Found with id: "
                                                + id
                                ));

        if (!role.equals("USER")
                && !role.equals("HR")
                && !role.equals("ADMIN")) {

            throw new IllegalArgumentException(
                    "Invalid role"
            );
        }

        user.setRole(role);

        User updatedUser =
                userRepository.save(user);

        return userMapper.toResponseDto(
                updatedUser
        );
    }

    @Override
    public void deleteUser(Long id) {

        User user =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "User Not Found with id: "
                                                + id
                                ));

        userRepository.delete(user);
    }
}