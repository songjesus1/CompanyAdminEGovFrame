package com.example.companyadmin.domain.asset.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Schema(description = "자산 상태 변경 요청 DTO")
public record UpdateAssetStatusRequestDto(
        @Schema(description = "자산 id 리스트", example = "[1,2]")
        List<Long> assetIds,

        @Schema(description = "자산 상태 상세코드 id", example = "1")
        @NotNull(message = "자산 상태 상세코드 id는 필수입니다.")
        @Min(value = 1, message = "자산 상태 상세코드 id는 1 이상이어야 합니다.")
        Long statusCodeId
) {
}
