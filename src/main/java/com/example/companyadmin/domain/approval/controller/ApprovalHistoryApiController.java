package com.example.companyadmin.domain.approval.controller;

import com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryRequestDto;
import com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryResponseDto;
import com.example.companyadmin.domain.approval.service.ApprovalHistoryService;
import com.example.companyadmin.global.common.ApiResponse;
import com.example.companyadmin.global.common.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "전자결재/ 내 기안 / 결재 이력 (approval/history)", description = "전자결재/ 내 기안 / 결재 이력 관련 api")
@RestController
@RequestMapping("/api/approval/history")
@RequiredArgsConstructor
public class ApprovalHistoryApiController {
    private final ApprovalHistoryService approvalHistoryService;

    @Operation(
            summary = "내 기안/결재 이력 목록 API",
            description = "내 기안/결재 이력 목록을 조회합니다"
    )
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<PageResponse<ApprovalHistoryResponseDto>>> getApprovalHistoryList(
            HttpServletRequest servletRequest,
            @ParameterObject ApprovalHistoryRequestDto request,
            @ParameterObject @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        PageResponse<ApprovalHistoryResponseDto> response =
                approvalHistoryService.getApprovalHistoryList(servletRequest, request, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
