package com.example.companyadmin.domain.approval.service;

import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalDetailResponseDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListRequestDto;
import com.example.companyadmin.domain.approval.dto.pendingapproval.PendingApprovalListResponseDto;
import com.example.companyadmin.domain.approval.entity.Proposal;
import com.example.companyadmin.domain.approval.entity.ProposalApproval;
import com.example.companyadmin.domain.approval.repository.ProposalApprovalRepository;
import com.example.companyadmin.domain.approval.repository.ProposalRepository;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.domain.system.repository.CommonDetailCodeRepository;
import com.example.companyadmin.global.common.CommonCodeUtils;
import com.example.companyadmin.global.common.PageResponse;
import com.example.companyadmin.global.config.security.JwtTokenProvider;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PendingApprovalServiceImpl extends EgovAbstractServiceImpl implements PendingApprovalService{
    @Value("${file.file-server-url}")
    private String fileServerUrl;

    private final JwtTokenProvider jwtTokenProvider;

    private final CommonDetailCodeRepository commonDetailCodeRepository;
    private final AdminUserRepository adminUserRepository;
    private final ProposalRepository proposalRepository;
    private final ProposalApprovalRepository proposalApprovalRepository;

    private static @NonNull List<ProposalApproval> createProposalApprovalList(List<Proposal> proposalList, AdminUser adminUser, CommonDetailCode approvalCode) {
        List<ProposalApproval> proposalApprovalList = new ArrayList<>();
        for(Proposal p: proposalList){
            if(!p.getProposalAdminUserId().equals(adminUser.getId())){
                throw new CustomException(ErrorCode.PROPOSAL_MANAGER_ADMIN_NOT_MATCH);
            }

            //Long proposalId, Long approvalStatusCodeId
            ProposalApproval proposalApproval = new ProposalApproval(
                    p.getId(), approvalCode.getId()
            );
            proposalApprovalList.add(proposalApproval);
        }
        return proposalApprovalList;
    }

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

    @Override
    public void approvalProposal(HttpServletRequest servletRequest, List<Long> proposalIds) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(servletRequest, adminUserRepository);

        CommonDetailCode approvalCode = commonDetailCodeRepository.findDetailCodeByDetailCodeId(
                CommonCodeUtils.APPROVAL_COMPLETE, CommonCodeUtils.APPROVAL_STATUS
        );
        List<Proposal> proposalList = proposalRepository.findAllById(proposalIds);
        List<ProposalApproval> proposalApprovalList = createProposalApprovalList(proposalList, adminUser, approvalCode);
        proposalApprovalRepository.saveAll(proposalApprovalList);
    }

    @Override
    public void rejectProposal(HttpServletRequest servletRequest, List<Long> proposalIds) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(servletRequest, adminUserRepository);

        CommonDetailCode approvalCode = commonDetailCodeRepository.findDetailCodeByDetailCodeId(
                CommonCodeUtils.APPROVAL_REJECT, CommonCodeUtils.APPROVAL_STATUS
        );
        List<Proposal> proposalList = proposalRepository.findAllById(proposalIds);
        List<ProposalApproval> proposalApprovalList = createProposalApprovalList(proposalList, adminUser, approvalCode);
        proposalApprovalRepository.saveAll(proposalApprovalList);
    }
}
