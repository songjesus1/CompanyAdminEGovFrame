package com.example.companyadmin.domain.approval.dto.pendingapproval;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "결재 승인 또는 반려 요청 DTO")
public record ApprovalRequestDto(
        @Schema(description = "문서 id 리스트", example = "[1, 2]")
        List<Long> proposalIds
) {
}
