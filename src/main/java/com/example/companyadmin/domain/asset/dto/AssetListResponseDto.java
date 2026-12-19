package com.example.companyadmin.domain.asset.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "전체 자산 리스트 응답 DTO")
public record AssetListResponseDto(
        @Schema(description = "자산 id", example = "1")
        Long id,

        @Schema(description = "자산 번호", example = "AST-2026-00001")
        String assetNumber,

        @Schema(description = "자산 분류", example = "노트북")
        String assetType,

        @Schema(description = "모델명", example = "LG Gram 16")
        String modelName,

        @Schema(description = "현재 사용자명", example = "홍길동")
        String currentUserName,

        @Schema(description = "현재 사용자가 속한 부서명", example = "인사팀")
        String currentUserDepartment,

        @Schema(description = "현재 사용자명 + 현재 사용자가 속한 부서명", example = "홍길동(인사팀)")
        String currentUser,

        @Schema(description = "구매일(yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate introductionDt,

        @Schema(description = "자산 상태", example = "재고")
        String assetStatus,

        @Schema(description = "자산 상태 코드", example = "USING")
        String assetStatusCode
) {
}
