package com.example.companyadmin.domain.approval.dto.assetproposalwrite;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "기안문 작성 시 자산 검색 조건 DTO")
public record ProposalWriteAssetRequestDto(
        @Schema(description = "문서 종류 상세코드 id", example = "1")
        Long docTypeCodeId,

        @Parameter(description = "자산 분류 상세코드 id (0 또는 미입력 시 전체 조회)", example = "0")
        Long typeCodeId,

        @Parameter(description = "검색어 (모델명 또는 자산번호)", example = "LG Gram 16")
        String keyword
) {
        public ProposalWriteAssetRequestDto {
                if (typeCodeId == null) {
                        typeCodeId = 0L;
                }
        }
}
