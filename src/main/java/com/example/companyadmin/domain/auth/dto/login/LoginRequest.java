package com.example.companyadmin.domain.auth.dto.login;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    @NotBlank(message = "사번은 필수입니다.")
    String userNumber,

    @NotBlank(message = "비밀번호는 필수입니다.")
    String password
) {
}
