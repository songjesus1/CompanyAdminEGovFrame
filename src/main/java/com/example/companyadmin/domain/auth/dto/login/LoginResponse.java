package com.example.companyadmin.domain.auth.dto.login;

public record LoginResponse (
    String accessToken,
    String refreshToken
){
}
