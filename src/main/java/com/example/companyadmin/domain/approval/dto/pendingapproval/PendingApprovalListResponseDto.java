package com.example.companyadmin.domain.approval.dto.pendingapproval;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "결재 대기함 검색 응답 DTO")
public record PendingApprovalListResponseDto(
        @Schema(description = "문서 id", example = "1")
        Long id,

        @Schema(description = "문서 번호", example = "AST-2026-00001")
        String docNumber,

        @Schema(description = "문서 제목", example = "문서 제목")
        String title,

        @Schema(description = "기안자명", example = "홍길동")
        String proposalAdminUserName,

        @Schema(description = "기안자가 속한 부서명", example = "인사팀")
        String proposalAdminDepartment,

        @Schema(description = "기안자명 + 부서명", example = "홍길동 (인사팀)")
        String proposalAdmin,

        @Schema(description = "기안일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate createdAt
) {
}
