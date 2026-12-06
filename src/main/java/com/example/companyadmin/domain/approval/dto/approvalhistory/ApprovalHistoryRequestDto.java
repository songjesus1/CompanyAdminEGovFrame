package com.example.companyadmin.domain.approval.dto.approvalhistory;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Schema(description = "내 기안/결재 이력 목록 요청 DTO")
public record ApprovalHistoryRequestDto (
        @Schema(description = "기안/결재 구분 상세코드 id(0 또는 미입력 시 전체 조회)", example = "0")
        Long approvalTypeCodeId,

        @Schema(description = "기안일 시작날짜 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate proposalCreatedStartAt,

        @Schema(description = "기안일 끝날짜 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate proposalCreatedEndAt,

        @Schema(description = "문서 상태 상세코드 id(0 또는 미입력 시 전체 조회)", example = "0")
        Long approvalStatusCodeId,

        @Schema(description = "검색어 (제목 또는 문서 번호)", example = "AST-2024-00001")
        String keyword
){
    public ApprovalHistoryRequestDto {
        if (approvalTypeCodeId == null) {
            approvalTypeCodeId = 0L;
        }
        if (approvalStatusCodeId == null){
            approvalStatusCodeId = 0L;
        }
    }
}
