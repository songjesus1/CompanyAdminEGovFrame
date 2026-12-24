package com.example.companyadmin.domain.common.service;

import com.example.companyadmin.domain.approval.repository.ProposalRepository;
import com.example.companyadmin.domain.asset.repository.AdminUserAssetRepository;
import com.example.companyadmin.domain.common.dto.AdminUserInfoResponseDto;
import com.example.companyadmin.domain.common.dto.DashBoardProposalListResponseDto;
import com.example.companyadmin.domain.common.dto.DashBoardStatResponseDto;
import com.example.companyadmin.domain.system.dto.commoncode.DetailCodeListResponseDto;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import com.example.companyadmin.domain.system.repository.AdminUserAuthRepository;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.domain.system.repository.CommonDetailCodeRepository;
import com.example.companyadmin.domain.system.repository.CommonGroupCodeRepository;
import com.example.companyadmin.global.config.security.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CommonServiceImpl extends EgovAbstractServiceImpl implements CommonService {
    private final Executor taskExecutor;

    private final JwtTokenProvider jwtTokenProvider;

    private final AdminUserRepository adminUserRepository;
    private final AdminUserAuthRepository adminUserAuthRepository;
    private final AdminUserAssetRepository adminUserAssetRepository;
    private final CommonGroupCodeRepository commonGroupCodeRepository;
    private final CommonDetailCodeRepository commonDetailCodeRepository;
    private final ProposalRepository proposalRepository;

    @Override
    public Map<String, List<DetailCodeListResponseDto>> getUsingDetailCodeList(List<String> groupCodeIds) {
        if (groupCodeIds == null || groupCodeIds.isEmpty()) {
            return Collections.emptyMap();
        }

        // 문자열 groupCodeId로 CommonGroupCode 조회 (PK와 문자열 ID 매핑용)
        List<CommonGroupCode> groupCodes = commonGroupCodeRepository.findByGroupCodeIdIn(groupCodeIds);
        if (groupCodes.isEmpty()) {
            return Collections.emptyMap();
        }

        // Map<Long(PK), String(그룹코드명)> 생성 (예: 1L -> "AUTH_GRP")
        Map<Long, String> groupIdToCodeMap = groupCodes.stream()
                .collect(Collectors.toMap(CommonGroupCode::getId, CommonGroupCode::getGroupCodeId));

        // 조회된 그룹코드 PK 리스트로 사용 중인("Y") 상세코드 한 번에 조회 (정렬 포함)
        List<CommonDetailCode> detailCodes = commonDetailCodeRepository
                .findByCommonGroupCodeIdInAndUseYnOrderBySortAsc(groupIdToCodeMap.keySet(), "Y");

        // 그룹코드 문자열 기준으로 Map<String, List<DetailCodeListResponseDto>> 그룹핑
        Map<String, List<DetailCodeListResponseDto>> resultMap = detailCodes.stream()
                .collect(Collectors.groupingBy(
                        detail -> groupIdToCodeMap.get(detail.getCommonGroupCodeId()),
                        Collectors.mapping(DetailCodeListResponseDto::from, Collectors.toList()) // DTO 변환 메서드에 맞게 수정
                ));

        // 요청한 groupCodeIds 중 상세코드가 0건인 그룹도 빈 리스트([])로 보장하고 싶다면 추가
        groupCodeIds.forEach(codeId -> resultMap.putIfAbsent(codeId, Collections.emptyList()));

        return resultMap;
    }

    @Override
    public List<String> findAdminMenuList(HttpServletRequest request) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(request, adminUserRepository);

        return adminUserAuthRepository.findAdminMenuList(adminUser.getId());
    }

    @Override
    public DashBoardStatResponseDto getDashBoardStatus(HttpServletRequest request) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(request, adminUserRepository);

        //결재 대기 문서
        CompletableFuture<Long> pendingProposalCount = CompletableFuture.supplyAsync(
                proposalRepository::getPendingProposalCount,
                taskExecutor
        );

        //진행 중인 내 기안
        CompletableFuture<Long> pendingMyProposalCount = CompletableFuture.supplyAsync(
                () -> proposalRepository.getPendingMyProposalCount(adminUser.getId()),
                taskExecutor
        );

        //보유 자산 현황
        CompletableFuture<Long> myRetentionAssetCountFuture = CompletableFuture.supplyAsync(
                () -> adminUserAssetRepository.getMyRetentionAssetCount(adminUser.getId()),
                taskExecutor
        );

        //수리/반납 예정
        CompletableFuture<Long> repairOrReturnPlannedCount = CompletableFuture.supplyAsync(
                proposalRepository::getRepairOrReturnPlannedCount,
                taskExecutor
        );

        CompletableFuture.allOf(pendingProposalCount, pendingMyProposalCount, myRetentionAssetCountFuture, repairOrReturnPlannedCount).join();

        return new DashBoardStatResponseDto(
                pendingProposalCount.join(),
                pendingMyProposalCount.join(),
                myRetentionAssetCountFuture.join(),
                repairOrReturnPlannedCount.join()
        );
    }

    @Override
    public List<DashBoardProposalListResponseDto> getDashBoardProposalList() {
        return proposalRepository.getDashBoardProposalList();
    }

    @Override
    public AdminUserInfoResponseDto getAdminUserInfo(HttpServletRequest request) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(request, adminUserRepository);
        CommonDetailCode departmentCode = commonDetailCodeRepository.findByIdEquals(adminUser.getDepartmentCodeId());

        return AdminUserInfoResponseDto.from(adminUser, departmentCode);
    }
}
