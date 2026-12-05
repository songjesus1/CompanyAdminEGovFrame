package com.example.companyadmin.domain.approval.dto.assetproposalwrite;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Schema(description = "기안문 작성 요청 DTO")
public record CreateAssetProposalRequestDto(
        @Schema(description = "문서 종류 상세코드 id", example = "1")
        @NotNull(message = "문서 종류 상세코드 id는 필수입니다.")
        @Min(value = 1, message = "문서 종류 상세코드 id는 1 이상이어야 합니다.")
        Long docTypeCodeId,

        @Schema(description = "제목", example = "문서 제목")
        @NotBlank(message = "제목은 필수입니다.")
        @Size(max = 100, message = "제목은 100자 이내로 입력해주세요.")
        String title,

        @Schema(description = "자산 id", example = "1")
        @NotNull(message = "자산 id는 필수입니다.")
        @Min(value = 1, message = "자산 id는 1 이상이어야 합니다.")
        Long assetId,

        @Schema(description = "희망 처리일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @NotNull(message = "희망 처리일은 필수입니다.")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate targetCompletionDt,

        @Schema(description = "상세 사유", example = "사유 내용")
        String reason,

        @Schema(description = "비고", example = "비고 내용")
        String comment
) {
}
