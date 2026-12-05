package com.example.companyadmin.domain.approval.dto.pendingapproval;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "결재 대기함 검색 요청 DTO")
public record PendingApprovalListRequestDto(
        @Schema(description = "문서 종류 상세코드 id", example = "1")
        Long docTypeCodeId,

        @Schema(description = "기안일 시작 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate createdStartAt,

        @Schema(description = "기안일 끝 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate createdEndAt,

        @Schema(description = "검색어 (기안자명)", example = "홍길동")
        String keyword
) {
    public PendingApprovalListRequestDto {
        if (docTypeCodeId == null) {
            docTypeCodeId = 0L;
        }
    }
}
