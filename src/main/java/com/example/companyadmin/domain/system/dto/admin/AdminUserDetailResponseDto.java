package com.example.companyadmin.domain.system.dto.admin;

import com.example.companyadmin.domain.system.entity.AdminUser;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.util.List;

@Schema(description = "사원 상세정보 응답 DTO")
public record AdminUserDetailResponseDto (
        @Schema(description = "사번", example = "E2026112901")
        String userNumber,

        @Schema(description = "이름", example = "홍길동")
        String name,

        @Schema(description = "부서 상세코드 id", example = "1")
        Long departmentCodeId,

        @Schema(description = "직급 상세코드 id", example = "1")
        Long jobGradeCodeId,

        @Schema(description = "권한 그룹 상세코드 id", example = "1")
        Long authGroupCodeId,

        @Schema(description = "사용여부", example = "Y")
        String useYn,

        @Schema(description = "세부 권한 id 리스트", example = "[1,2]")
        List<Long> detailAuthCodeIds
){
    public static AdminUserDetailResponseDto from(AdminUser adminUser, List<Long> detailAuthCodeIds){
        return new AdminUserDetailResponseDto(
                adminUser.getUserNumber(),
                adminUser.getName(),
                adminUser.getDepartmentCodeId(),
                adminUser.getJobGradeCodeId(),
                adminUser.getAuthGroupCodeId(),
                adminUser.getUseYn(),
                detailAuthCodeIds
        );
    }
}
