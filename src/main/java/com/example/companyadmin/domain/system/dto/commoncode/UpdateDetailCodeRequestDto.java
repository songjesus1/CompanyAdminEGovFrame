package com.example.companyadmin.domain.system.dto.commoncode;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "상세코드 수정 요청 DTO")
public record UpdateDetailCodeRequestDto(
        @Schema(description = "상세코드 id", example = "1")
        @NotNull(message = "상세코드 id는 필수입니다.")
        @Min(value = 1, message = "상세코드 id는 1 이상이어야 합니다.")
        Long id,

        @Schema(description = "코드명", example = "일반사용자")
        @NotBlank(message = "코드명은 필수입니다.")
        @Size(max = 30, message = "코드명은 30자 이내로 입력해주세요.")
        String detailCodeName,

        @Schema(description = "정렬순서(순서 입력 시 중복 순서는 뒤로 밀려나게 됩니다.)", example = "1")
        @NotNull(message = "정렬순서는 필수입니다.")
        @Min(value = 1, message = "정렬순서는 1 이상이어야 합니다.")
        Long sort,

        @Schema(description = "사용여부(Y 또는 N으로 입력)", example = "Y", allowableValues = {"Y", "N"})
        @NotBlank(message = "사용여부는 필수입니다.")
        @Pattern(regexp = "^[YN]$", message = "사용여부는 'Y' 또는 'N'만 입력 가능합니다.")
        String useYn,

        @Schema(description = "상세코드 설명", example = "설명")
        String comment
) {
}
