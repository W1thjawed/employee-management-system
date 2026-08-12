package com.champion.EmsApplication.controller;


import com.champion.EmsApplication.dto.request.AuthRequestDto;
import com.champion.EmsApplication.dto.response.AuthResponseDto;
import com.champion.EmsApplication.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;




    @PostMapping("/register")
    public AuthResponseDto register(@RequestBody AuthRequestDto request) {
        return authService.register(request);
    }


    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody AuthRequestDto request) {
        return authService.login(request);
    }


}


