package com.example.companyadmin.domain.system.dto.admin;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.List;

@Schema(description = "사원 수정 요청 DTO")
public record UpdateAdminUserRequestDto(
        @Schema(description = "사원 id", example = "1")
        @NotNull(message = "사원 id는 필수입니다.")
        @Min(value = 1, message = "사원 id는 1 이상이어야 합니다.")
        Long id,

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
        Long authGroupCodeId,

        @Schema(description = "세부 권한 id 리스트", example = "[1,2]")
        List<Long> detailAuthCodeIds
) {
}
