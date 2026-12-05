package com.example.companyadmin.domain.approval.service;

import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalDetailResponseDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListRequestDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListResponseDto;
import com.example.companyadmin.global.common.PageResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PendingApprovalService {
    PageResponse<PendingApprovalListResponseDto> getPendingApprovalList(
            HttpServletRequest servletRequest,
            PendingApprovalListRequestDto request,
            Pageable pageable
    );

    PendingApprovalDetailResponseDto getPendingApprovalDetail(Long id);

    void approvalProposal(HttpServletRequest servletRequest, List<Long> proposalIds);

    void rejectProposal(HttpServletRequest servletRequest, List<Long> proposalIds);
}
