package com.example.companyadmin.domain.asset.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "자산 수정 요청 DTO")
public record UpdateAssetRequestDto(
        @Schema(description = "자산 id", example = "1")
        @NotNull(message = "자산 id는 필수입니다.")
        @Min(value = 1, message = "자산 id는 1 이상이어야 합니다.")
        Long id,

        @Schema(description = "모델명", example = "LG Gram 16")
        @NotBlank(message = "모델명은 필수입니다.")
        @Size(max = 50, message = "모델명은 50자 이내로 입력해주세요.")
        String modelName,

        @Schema(description = "제조사", example = "LG")
        @NotBlank(message = "제조사는 필수입니다.")
        @Size(max = 50, message = "제조사는 50자 이내로 입력해주세요.")
        String manufacturer,

        @Schema(description = "구매 가격", example = "1000")
        @NotNull(message = "구매 가격은 필수입니다.")
        @Min(value = 1000, message = "구매 가격은 1000 이상이어야 합니다.")
        Long price,

        @Schema(description = "구매처", example = "LG공식파트너")
        @NotBlank(message = "구매처는 필수입니다.")
        @Size(max = 50, message = "구매처는 50자 이내로 입력해주세요.")
        String storeName,

        @Schema(description = "보증기간 상세코드 id", example = "1")
        @NotNull(message = "보증기간 상세코드 id는 필수입니다.")
        @Min(value = 1, message = "보증기간 상세코드 id는 1 이상이어야 합니다.")
        Long warrantyPeriodCodeId,

        @Schema(description = "비고", example = "비고내용")
        String comment
) {
}
