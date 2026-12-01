package com.example.companyadmin.domain.auth.dto.login;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "JWT 인증 토큰 응답 DTO")
public record TokenResponse(
    @Schema(
            description = "API 요청 시 Authorization 헤더(Bearer 방식)에 담아 보내는 인증용 액세스 토큰 (유효기간: 30분)",
            example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiIyMDI2MDAwMSIsImF1dGgiOiJBUFBST1ZBTF9XUklURSIsImV4cCI6MTc5NjEyMzQ1Nn0..."
    )
    String accessToken,

    @Schema(
            description = "액세스 토큰 만료(401) 시 /api/auth/refresh 에서 헤더에 담아 새 토큰을 발급받는 갱신용 리프레시 토큰 (유효기간: 7일)",
            example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiIyMDI2MDAwMSIsImV4cCI6MTc5NjcyODI1Nn0..."
    )
    String refreshToken
){
}
