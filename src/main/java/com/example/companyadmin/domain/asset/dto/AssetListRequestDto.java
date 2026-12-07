package com.example.companyadmin.domain.asset.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

@Schema(description = "전체 자산 리스트 요청 DTO")
public record AssetListRequestDto(
        @Schema(description = "자산 분류 상세코드 id (0 또는 미입력 시 전체 조회)", example = "0")
        Long typeCodeId,

        @Schema(description = "자산 상태 상세코드 id (0 또는 미입력 시 전체 조회)", example = "0")
        Long statusCodeId,

        @Schema(description = "구매일 시작날짜 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate introductionStartDt,

        @Schema(description = "구매일 끝날짜 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate introductionEndDt,

        @Schema(description = "검색어 (자산번호 또는 사용자명)", example = "홍길동")
        String keyword,

        @Schema(description = "페이징 여부(Y 또는 N으로 입력, N일 경우 전체 페이지)", example = "Y", allowableValues = {"Y", "N"})
        @NotBlank(message = "페이징 여부는 필수입니다.")
        @Pattern(regexp = "^[YN]$", message = "페이징 여부는 'Y' 또는 'N'만 입력 가능합니다.")
        String pageAbleYn
) {
    public AssetListRequestDto {
        if (typeCodeId == null) {
            typeCodeId = 0L;
        }
        if (statusCodeId == null) {
            statusCodeId = 0L;
        }
    }
}
