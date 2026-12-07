package com.example.companyadmin.domain.common.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "대시보드 최근 결재 진행 현황 응답 DTO")
public record DashBoardProposalListResponseDto(
        @Schema(description = "문서 번호", example = "AST-2026-00001")
        String docNumber,

        @Schema(description = "문서 제목", example = "문서 제목")
        String title,

        @Schema(description = "기안자명", example = "홍길동")
        String proposalAdminUserName,

        @Schema(description = "최종 수정일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate lastModifiedDt,

        @Schema(description = "승인 상태", example = "승인완료")
        String approvalStatus
) {
}
