package com.example.companyadmin.domain.system.dto.admin;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "신규 사원 등록 요청 DTO")
public record CreateAdminUserRequestDto(
        @Schema(description = "사번", example = "E2026112901")
        @NotBlank(message = "사번은 필수입니다.")
        @Size(max = 30, message = "사번은 30자 이내로 입력해주세요.")
        String userNumber,

        @Schema(description = "이름", example = "홍길동")
        @NotBlank(message = "이름은 필수입니다.")
        @Size(max = 30, message = "이름은 30자 이내로 입력해주세요.")
        String name,

        @Schema(description = "비밀번호", example = "password")
        @NotBlank(message = "비밀번호는 필수입니다.")
        @Size(max = 30, message = "비밀번호는 30자 이내로 입력해주세요.")
        String password,

        @Schema(description = "사용여부(Y 또는 N으로 입력)", example = "Y", allowableValues = {"Y", "N"})
        @NotBlank(message = "사용여부는 필수입니다.")
        @Pattern(regexp = "^[YN]$", message = "사용여부는 'Y' 또는 'N'만 입력 가능합니다.")
        String useYn,

        @Schema(description = "부서 상세코드 id", example = "1")
        @NotNull(message = "부서 상세코드 id는 필수입니다.")
        @Min(value = 1, message = "부서 상세코드 id는 1 이상이어야 합니다.")
        Long departmentCodeId,

        @Schema(description = "직급 상세코드 id", example = "1")
        @NotNull(message = "직급 상세코드 id는 필수입니다.")
        @Min(value = 1, message = "직급 상세코드 id는 1 이상이어야 합니다.")
        Long jobGradeCodeId,

        @Schema(description = "권한 그룹 상세코드 id", example = "1")
        @NotNull(message = "권한 그룹 상세코드 id는 필수입니다.")
        @Min(value = 1, message = "권한 그룹 상세코드 id는 1 이상이어야 합니다.")
        Long authGroupCodeId
) {
}
