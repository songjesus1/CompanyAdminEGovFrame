package com.example.companyadmin.domain.asset.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "자산 담당자 리스트 응답 DTO")
public record AssetManagerAdminSearchListResponseDto(
        @Schema(description = "담당자 id", example = "1")
        Long id,

        @Schema(description = "담당자명", example = "홍길동")
        String name,

        @Schema(description = "담당자가 속한 부서", example = "인사팀")
        String department
) {
}
