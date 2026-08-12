package com.champion.EmsApplication.mapper;

import com.champion.EmsApplication.dto.response.UserResponseDto;
import com.champion.EmsApplication.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponseDto toResponseDto(User user) {

        UserResponseDto dto =
                new UserResponseDto();

        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole());

        return dto;
    }
}