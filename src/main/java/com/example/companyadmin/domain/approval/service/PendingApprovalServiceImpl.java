package com.example.companyadmin.domain.approval.service;

import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalDetailResponseDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListRequestDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListResponseDto;
import com.example.companyadmin.domain.approval.repository.ProposalRepository;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.global.common.PageResponse;
import com.example.companyadmin.global.config.security.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
@Transactional
public class PendingApprovalServiceImpl extends EgovAbstractServiceImpl implements PendingApprovalService{
    @Value("${file.file-server-url}")
    private String fileServerUrl;

    private final JwtTokenProvider jwtTokenProvider;

    private final AdminUserRepository adminUserRepository;
    private final ProposalRepository proposalRepository;

    @Override
    public PageResponse<PendingApprovalListResponseDto> getPendingApprovalList(
            HttpServletRequest servletRequest,
            PendingApprovalListRequestDto request,
            Pageable pageable
    ) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(servletRequest, adminUserRepository);

        LocalDateTime startDateTime = request.createdStartAt().atStartOfDay();

        LocalDateTime endDateTime = request.createdEndAt().atTime(LocalTime.MAX);

        Page<PendingApprovalListResponseDto> response = proposalRepository.getPendingApprovalList(
                adminUser.getId(),
                request.docTypeCodeId(),
                startDateTime,
                endDateTime,
                request.keyword(),
                pageable
        );
        return PageResponse.of(response);
    }

    @Override
    public PendingApprovalDetailResponseDto getPendingApprovalDetail(Long id) {
        return proposalRepository.getPendingApprovalDetail(id, fileServerUrl);
    }
}
