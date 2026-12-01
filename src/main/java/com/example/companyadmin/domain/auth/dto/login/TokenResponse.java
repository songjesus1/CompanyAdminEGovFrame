package com.example.companyadmin.domain.auth.dto.login;

public record TokenResponse(
    String accessToken,
    String refreshToken
){
}
