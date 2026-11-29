package com.example.companyadmin.domain.auth.controller;

import com.example.companyadmin.domain.auth.dto.login.LoginRequest;
import com.example.companyadmin.domain.auth.dto.login.LoginResponse;
import com.example.companyadmin.domain.auth.service.AuthService;
import com.example.companyadmin.global.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthApiController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {
        LoginResponse loginResponse = authService.login(request);
        return ResponseEntity.ok(ApiResponse.ok(loginResponse));
    }
}
