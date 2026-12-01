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

    //관리자 로그인 api
    //사번(아이디), 비밀번호 입력으로 사번이 맞는 유저를 찾고, 입력한 비밀번호와 해당 관리자의 비밀번호가 맞는지 확인합니다.
    //비밀번호는 passwordEncoder로 암호화되어 있습니다.
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {
        LoginResponse loginResponse = authService.login(request);
        return ResponseEntity.ok(ApiResponse.ok(loginResponse));
    }
}
