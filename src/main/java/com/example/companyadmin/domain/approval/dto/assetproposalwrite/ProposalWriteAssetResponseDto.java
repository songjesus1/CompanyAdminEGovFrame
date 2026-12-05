package com.example.companyadmin.domain.approval.dto.assetproposalwrite;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "기안문 작성 시 자산 검색 결과 응답 DTO")
public record ProposalWriteAssetResponseDto(
        @Schema(description = "자산 id", example = "1")
        Long id,

        @Schema(description = "자산 번호", example = "AST-2026-00001")
        String assetNumber,

        @Schema(description = "분류", example = "노트북")
        String type,

        @Schema(description = "모델명", example = "LG Gram 16")
        String modelName,

        @Schema(description = "상태", example = "재고")
        String status
) {
}
