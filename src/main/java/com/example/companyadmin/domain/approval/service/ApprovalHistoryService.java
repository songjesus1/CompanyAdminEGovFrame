package com.example.companyadmin.domain.approval.service;

import com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryRequestDto;
import com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryResponseDto;
import com.example.companyadmin.global.common.PageResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Pageable;

public interface ApprovalHistoryService {
    PageResponse<ApprovalHistoryResponseDto> getApprovalHistoryList(
            HttpServletRequest servletRequest,
            ApprovalHistoryRequestDto request,
            Pageable pageable
    );
}
