package com.example.companyadmin.domain.approval.dto.pendingapproval;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "결재 대기함 상세 응답 DTO")
public record PendingApprovalDetailResponseDto(
        @Schema(description = "문서 id", example = "1")
        Long id,

        @Schema(description = "문서 번호", example = "AST-2026-00001")
        String docNumber,

        @Schema(description = "기안일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate createdAt,

        @Schema(description = "기안자명", example = "홍길동")
        String proposalAdminUserName,

        @Schema(description = "기안자가 속한 부서명", example = "인사팀")
        String proposalAdminDepartment,

        @Schema(description = "기안자의 직급", example = "대리")
        String proposalAdminJobGrade,

        @Schema(description = "기안자 정보", example = "홍길동 (인사팀 / 대리)")
        String proposalAdmin,

        @Schema(description = "문서 제목", example = "문서 제목")
        String title,

        @Schema(description = "신청 사유", example = "신청 사유")
        String reason,

        @Schema(description = "수령 희망일 (yyyy-MM-dd)", example = "2026-12-03", type = "string", format = "date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate targetCompletionDt,

        @Schema(description = "비고", example = "비고 내용")
        String comment,

        @Schema(description = "자산 분류", example = "노트북")
        String assetType,

        @Schema(description = "자산 모델명", example = "LG Gram 16")
        String assetModelName,

        @Schema(description = "자산 시리얼 번호", example = "LGS51202401")
        String assetSerialNumber,

        @Schema(description = "자산 번호", example = "AST-2026-00001")
        String assetNumber,

        @Schema(description = "첨부파일명", example = "견적서_노트북.pdf")
        String fileName,

        @Schema(description = "첨부파일 사이즈(바이트 단위)", example = "4796289")
        Long fileSize,

        @Schema(description = "첨부파일 다운로드 url", example = "http://fileurl.com/filedownload.pdf")
        String fileDownloadUrl
) {
}
