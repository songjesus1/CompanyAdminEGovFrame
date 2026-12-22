package com.example.companyadmin.domain.asset.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "자산 상세정보 DTO")
public record AssetDetailResponseDto(
        @Schema(description = "자산 id", example = "1")
        Long id,

        @Schema(description = "자산 분류 상세코드 id", example = "1")
        Long typeCodeId,

        @Schema(description = "모델명", example = "LG Gram 16")
        String modelName,

        @Schema(description = "제조사", example = "LG")
        String manufacturer,

        @Schema(description = "시리얼 번호", example = "LGS51202401")
        String serialNumber,

        @Schema(description = "도입일자 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate introductionDt,

        @Schema(description = "구매 가격", example = "1000")
        Long price,

        @Schema(description = "자산 상태 상세코드 id", example = "1")
        Long statusCodeId,

        @Schema(description = "구매처", example = "LG공식파트너")
        String storeName,

        @Schema(description = "보증기간 상세코드 id", example = "1")
        Long warrantyPeriodCodeId,

        @Schema(description = "현재 사용자명", example = "홍길동")
        String currentUserName,

        @Schema(description = "현재 사용자가 속한 부서명", example = "인사팀")
        String currentUserDepartment,

        @Schema(description = "현재 사용자명 + 현재 사용자가 속한 부서명", example = "홍길동(인사팀)")
        String currentUser,

        @Schema(description = "비고", example = "비고내용")
        String comment
) {
}
