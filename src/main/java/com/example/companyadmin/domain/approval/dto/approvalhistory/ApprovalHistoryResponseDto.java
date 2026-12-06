package com.example.companyadmin.domain.approval.dto.approvalhistory;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "내 기안/결재 이력 목록 응답 DTO")
public record ApprovalHistoryResponseDto(
        @Schema(description = "문서 번호", example = "AST-2026-00001")
        String docNumber,

        @Schema(description = "기안/결재 구분", example = "기안")
        String approvalType,

        @Schema(description = "문서 제목", example = "문서 제목")
        String title,

        @Schema(description = "기안자명", example = "홍길동")
        String proposalAdminUserName,

        @Schema(description = "기안일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate proposalCreatedAt,

        @Schema(description = "완료일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate approvalDt,

        @Schema(description = "승인 상태", example = "승인완료")
        String approvalStatus
) {
}
