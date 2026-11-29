package com.example.companyadmin.domain.auth.service;

import com.example.companyadmin.domain.auth.dto.login.LoginRequest;
import com.example.companyadmin.domain.auth.dto.login.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
