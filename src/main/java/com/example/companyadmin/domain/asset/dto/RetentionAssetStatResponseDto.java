package com.example.companyadmin.domain.asset.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "내 보유 자산 통계 응답 DTO")
public record RetentionAssetStatResponseDto(
        @Schema(description = "총 보유 자산", example = "3")
        Long totalHavingAsset,

        @Schema(description = "최근 지급일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate recentPaymentDate
) {
}
