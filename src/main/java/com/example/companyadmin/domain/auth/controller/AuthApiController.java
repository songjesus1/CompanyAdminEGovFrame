package com.example.companyadmin.domain.auth.controller;

import com.example.companyadmin.domain.auth.dto.login.LoginRequest;
import com.example.companyadmin.domain.auth.dto.login.TokenResponse;
import com.example.companyadmin.domain.auth.service.AuthService;
import com.example.companyadmin.global.common.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthApiController {

    private final AuthService authService;

    //관리자 로그인 api
    //사번(아이디), 비밀번호 입력으로 사번이 맞는 유저를 찾고, 입력한 비밀번호와 해당 관리자의 비밀번호가 맞는지 확인합니다.
    //비밀번호는 passwordEncoder로 암호화되어 있습니다.
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<TokenResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {
        TokenResponse tokenResponse = authService.login(request);
        return ResponseEntity.ok(ApiResponse.ok(tokenResponse));
    }

    //토큰 refresh api
    //accessToken이 아닌 refreshToken을 헤더에 넣어서 요청하면, 새로 발급되는 accessToken을 받습니다.
    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<TokenResponse>> tokenRefresh(
        HttpServletRequest request
    ){
        TokenResponse tokenResponse = authService.tokenRefresh(request);
        return ResponseEntity.ok(ApiResponse.ok(tokenResponse));
    }
}
