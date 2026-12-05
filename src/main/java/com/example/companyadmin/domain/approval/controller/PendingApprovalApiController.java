package com.example.companyadmin.domain.approval.controller;

import com.example.companyadmin.domain.approval.dto.pendingapproval.ApprovalRequestDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalDetailResponseDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListRequestDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListResponseDto;
import com.example.companyadmin.domain.approval.service.PendingApprovalService;
import com.example.companyadmin.global.common.ApiResponse;
import com.example.companyadmin.global.common.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "결재 대기함 (approval/pending)", description = "결재 대기함 페이지 관련 api")
@RestController
@RequestMapping("/api/approval/pending")
@RequiredArgsConstructor
public class PendingApprovalApiController {
    private final PendingApprovalService pendingApprovalService;

    @Operation(
            summary = "결재 대기함 리스트 API",
            description = "결재 대기함 리스트를 조회합니다."
    )
    @GetMapping("/get-pending-list")
    public ResponseEntity<ApiResponse<PageResponse<PendingApprovalListResponseDto>>> getPendingApprovalList(
            HttpServletRequest servletRequest,
            @ParameterObject PendingApprovalListRequestDto request,
            @ParameterObject @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        PageResponse<PendingApprovalListResponseDto> response =
                pendingApprovalService.getPendingApprovalList(servletRequest, request, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "결재 대기 문서 상세 API",
            description = "결재 대기 문서 상세정보를 조회합니다."
    )
    @GetMapping("/get-pending-detail")
    public ResponseEntity<ApiResponse<PendingApprovalDetailResponseDto>> getPendingDetail(
            @Schema(description = "문서 id", example = "1")
            Long id
    ){
        PendingApprovalDetailResponseDto response = pendingApprovalService.getPendingApprovalDetail(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "결재 승인 api",
            description = "선택한 id에 해당하는 모든 결재들을 승인합니다."
    )
    @PostMapping("/approval")
    public ResponseEntity<ApiResponse<Void>> approvalPending(
            HttpServletRequest servletRequest,
            @Valid @RequestBody ApprovalRequestDto request
    ){
        pendingApprovalService.approvalProposal(servletRequest, request.proposalIds());
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @Operation(
            summary = "결재 반려 api",
            description = "선택한 id에 해당하는 모든 결재들을 반려합니다."
    )
    @PostMapping("/reject")
    public ResponseEntity<ApiResponse<Void>> rejectPending(
            HttpServletRequest servletRequest,
            @Valid @RequestBody ApprovalRequestDto request
    ){
        pendingApprovalService.rejectProposal(servletRequest, request.proposalIds());
        return ResponseEntity.ok(ApiResponse.ok());
    }
}
