package com.example.companyadmin.domain.auth.dto.login;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "로그인 요청 DTO")
public record LoginRequest(

    @Schema(description = "사번 (로그인 아이디)", example = "E2023001")
    @NotBlank(message = "사번은 필수입니다.")
    String userNumber,

    @Schema(description = "비밀번호", example = "password")
    @NotBlank(message = "비밀번호는 필수입니다.")
    String password
) {
}
