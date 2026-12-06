package com.example.companyadmin.domain.approval.service;

import com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryRequestDto;
import com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryResponseDto;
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
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
@Transactional
public class ApprovalHistoryServiceImpl extends EgovAbstractServiceImpl implements ApprovalHistoryService {
    private final JwtTokenProvider jwtTokenProvider;

    private final CommonDetailCodeRepository commonDetailCodeRepository;
    private final AdminUserRepository adminUserRepository;
    private final ProposalRepository proposalRepository;

    @Override
    public PageResponse<ApprovalHistoryResponseDto> getApprovalHistoryList(
            HttpServletRequest servletRequest,
            ApprovalHistoryRequestDto request,
            Pageable pageable
    ) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(servletRequest, adminUserRepository);

        LocalDateTime startDateTime = request.proposalCreatedStartAt().atStartOfDay();

        LocalDateTime endDateTime = request.proposalCreatedEndAt().atTime(LocalTime.MAX);

        //기안/결재 코드 가져오기
        String approvalTypeCodeId = null;
        if(request.approvalTypeCodeId() != null && !request.approvalTypeCodeId().equals(0L)){
            CommonDetailCode approvalTypeCode = commonDetailCodeRepository.validateGroupCode(
                    request.approvalTypeCodeId(),
                    CommonCodeUtils.DRAFT_APPROVAL_TYPE
            );
            if(approvalTypeCode != null){
                approvalTypeCodeId = approvalTypeCode.getDetailCodeId();
            }else{
                throw new CustomException(ErrorCode.NO_DRAFT_APPROVAL_TYPE_CODE_SEARCHED);
            }
        }

        //문서 상태 코드 가져오기
        String approvalStatusCodeId = null;
        if(request.approvalStatusCodeId() != null && !request.approvalStatusCodeId().equals(0L)){
            CommonDetailCode approvalStatusCode = commonDetailCodeRepository.validateGroupCode(
                    request.approvalStatusCodeId(),
                    CommonCodeUtils.APPROVAL_STATUS
            );
            if(approvalStatusCode != null){
                approvalStatusCodeId = approvalStatusCode.getDetailCodeId();
            }else{
                throw new CustomException(ErrorCode.NO_APPROVAL_STATUS_TYPE_CODE_SEARCHED);
            }
        }

        return PageResponse.of(proposalRepository.getApprovalHistoryList(
                adminUser.getId(),
                approvalTypeCodeId,
                startDateTime,
                endDateTime,
                approvalStatusCodeId,
                request.keyword(),
                pageable
        ));
    }
}
