package com.example.companyadmin.domain.auth.controller;

import com.example.companyadmin.domain.auth.dto.login.LoginRequest;
import com.example.companyadmin.domain.auth.dto.login.TokenResponse;
import com.example.companyadmin.domain.auth.service.AuthService;
import com.example.companyadmin.global.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "인증 관리 (Auth)", description = "로그인, 토큰 재발급 API")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthApiController {

    private final AuthService authService;

    @Operation(
            summary = "회사원 로그인 api",
            description = "사번과 비밀번호를 검증하여 accessToken과 refreshToken을 발급합니다."
    )
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<TokenResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {
        TokenResponse tokenResponse = authService.login(request);
        return ResponseEntity.ok(ApiResponse.ok(tokenResponse));
    }

    @Operation(
            summary = "토큰 refresh api",
            description = "accessToken이 아닌 refreshToken을 헤더에 넣어서 요청하면, 새로 발급되는 accessToken을 받습니다."
    )
    @Parameter(
            name = HttpHeaders.AUTHORIZATION,
            description = "Bearer {RefreshToken} 형식으로 입력",
            required = true,
            in = ParameterIn.HEADER,
            example = "Bearer eyJhbGciOiJIUzI1NiJ9..."
    )
    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<TokenResponse>> tokenRefresh(
        HttpServletRequest request
    ){
        TokenResponse tokenResponse = authService.tokenRefresh(request);
        return ResponseEntity.ok(ApiResponse.ok(tokenResponse));
    }
}
