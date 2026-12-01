package com.example.companyadmin.domain.auth.service;

import com.example.companyadmin.domain.auth.dto.login.LoginRequest;
import com.example.companyadmin.domain.auth.dto.login.TokenResponse;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {
    TokenResponse login(LoginRequest request);

    TokenResponse tokenRefresh(HttpServletRequest request);
}
