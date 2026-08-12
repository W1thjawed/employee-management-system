package com.champion.EmsApplication.service;


import com.champion.EmsApplication.dto.request.AuthRequestDto;
import com.champion.EmsApplication.dto.response.AuthResponseDto;

public interface AuthService {

    AuthResponseDto register(AuthRequestDto request);

    AuthResponseDto login(AuthRequestDto request);
}
