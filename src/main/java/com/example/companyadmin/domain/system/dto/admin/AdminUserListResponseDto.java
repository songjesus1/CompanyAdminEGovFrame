package com.example.companyadmin.domain.system.dto.admin;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "사원 리스트 응답 DTO")
public record AdminUserListResponseDto(
        @Schema(description = "사원 id", example = "1")
        Long id,

        @Schema(description = "사번", example = "E2026112901")
        String userNumber,

        @Schema(description = "이름", example = "홍길동")
        String name,

        @Schema(description = "부서", example = "인사팀")
        String department,

        @Schema(description = "직급", example = "팀장")
        String jobGrade,

        @Schema(description = "권한 그룹", example = "마스터관리자")
        String authGroup
) {
}
