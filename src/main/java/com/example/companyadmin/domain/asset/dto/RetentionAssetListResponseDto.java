package com.example.companyadmin.domain.asset.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Schema(description = "내 보유 자산 목록 응답 DTO")
public record RetentionAssetListResponseDto(
        @Schema(description = "자산 id", example = "1")
        Long id,

        @Schema(description = "자산 번호", example = "AST-2026-00001")
        String assetNumber,

        @Schema(description = "자산 분류", example = "노트북")
        String assetType,

        @Schema(description = "모델명", example = "LG Gram 16")
        String modelName,

        @Schema(description = "지급일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate approvalDt,

        @Schema(description = "상태", example = "사용중")
        String status,

        @Schema(description = "비고", example = "비고 내용")
        String comment
) {
}
