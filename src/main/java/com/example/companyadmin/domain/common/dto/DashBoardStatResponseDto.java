package com.example.companyadmin.domain.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "대시보드 통계 응답 DTO")
public record DashBoardStatResponseDto(
        @Schema(description = "결재 대기 문서 수", example = "1")
        Long pendingProposalCount,

        @Schema(description = "진행 중인 내 기안", example = "1")
        Long pendingMyProposalCount,

        @Schema(description = "보유 자산 현황", example = "1")
        Long myRetentionAssetCount,

        @Schema(description = "수리/반납 예정", example = "1")
        Long repairOrReturnPlannedCount
) {
}
