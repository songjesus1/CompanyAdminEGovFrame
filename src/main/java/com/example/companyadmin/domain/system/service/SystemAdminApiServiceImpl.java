package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.admin.*;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.entity.AdminUserAuth;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import com.example.companyadmin.domain.system.repository.AdminUserAuthRepository;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.domain.system.repository.CommonDetailCodeRepository;
import com.example.companyadmin.domain.system.repository.CommonGroupCodeRepository;
import com.example.companyadmin.global.common.CommonCodeUtils;
import com.example.companyadmin.global.common.PageResponse;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SystemAdminApiServiceImpl extends EgovAbstractServiceImpl implements SystemAdminApiService{
    private final Executor taskExecutor;

    private final PasswordEncoder passwordEncoder;
    private final AdminUserRepository adminUserRepository;
    private final AdminUserAuthRepository adminUserAuthRepository;
    private final CommonGroupCodeRepository commonGroupCodeRepository;
    private final CommonDetailCodeRepository commonDetailCodeRepository;

    //사원 등록 시 부서,직급,권한 그룹 코드 검증 함수
    private AdminValidationCodeDto adminCodeValidate(
            Long departmentCodeId,
            Long jobGradeCodeId,
            Long authGroupCodeId
    ){
        //부서,직급,권한 그룹이 공통코드 데이터에 있는지 확인한다.
        List<Long> detailCodeIds = List.of(
                departmentCodeId,
                jobGradeCodeId,
                authGroupCodeId
        );
        List<String> groupCodeIds = CommonCodeUtils.adminUserGroupCodes;

        // 두 테이블 조회를 병렬로 실행
        CompletableFuture<Map<Long, CommonDetailCode>> detailFuture = CompletableFuture.supplyAsync(
                () -> commonDetailCodeRepository.findAllById(detailCodeIds).stream()
                        .collect(Collectors.toMap(CommonDetailCode::getId, Function.identity())),
                taskExecutor
        );

        CompletableFuture<Map<String, CommonGroupCode>> groupFuture = CompletableFuture.supplyAsync(
                () -> commonGroupCodeRepository.findByGroupCodeIdIn(groupCodeIds).stream()
                        .collect(Collectors.toMap(CommonGroupCode::getGroupCodeId, Function.identity())),
                taskExecutor
        );

        // 두 조회가 모두 끝날 때까지 대기
        CompletableFuture.allOf(detailFuture, groupFuture).join();

        Map<Long, CommonDetailCode> detailCodeMap = detailFuture.join();
        Map<String, CommonGroupCode> groupCodeMap = groupFuture.join();

        // 검증 로직

        //부서코드
        CommonDetailCode departmentDetailCode = CommonCodeUtils.validateCode(
                detailCodeMap.get(departmentCodeId),
                groupCodeMap.get(CommonCodeUtils.DEPARTMENT_GROUP_CODE),
                ErrorCode.NO_DEPARTMENT_CODE_SEARCHED
        );

        //직급코드
        CommonDetailCode jobGradeDetailCode = CommonCodeUtils.validateCode(
                detailCodeMap.get(jobGradeCodeId),
                groupCodeMap.get(CommonCodeUtils.JOB_GRADE_GROUP_CODE),
                ErrorCode.NO_JOB_GRADE_CODE_SEARCHED
        );

        //권한 그룹 코드
        CommonDetailCode authGroupDetailCode = CommonCodeUtils.validateCode(
                detailCodeMap.get(authGroupCodeId),
                groupCodeMap.get(CommonCodeUtils.AUTH_GROUP_GROUP_CODE),
                ErrorCode.NO_AUTH_GROUP_CODE_SEARCHED
        );

        return new AdminValidationCodeDto(departmentDetailCode, jobGradeDetailCode, authGroupDetailCode);
    }

    @Override
    public AdminUser createAdminUser(CreateAdminUserRequestDto request) {
        //부서,직급,권한 그룹이 공통코드 데이터에 있는지 확인한다.
        AdminValidationCodeDto adminValidationCodes = adminCodeValidate(
                request.departmentCodeId(), request.jobGradeCodeId(), request.authGroupCodeId()
        );

        //검증이 끝나면 생성 진행

        //비밀번호 암호화
        String encodedPassword = passwordEncoder.encode(request.password());

        //adminuser 생성
        AdminUser adminUser = new AdminUser(
                request.userNumber(),
                request.name(),
                encodedPassword,
                request.useYn(),
                adminValidationCodes.getDepartmentDetailCode().getId(),
                adminValidationCodes.getJobGradeDetailCode().getId(),
                adminValidationCodes.getAuthGroupDetailCode().getId()
        );
        return adminUserRepository.save(adminUser);
    }

    @Override
    public AdminUser updateAdminUser(UpdateAdminUserRequestDto request) {
        //해당 id의 adminuser가 있는지 확인
        AdminUser adminUser = adminUserRepository.findByIdEquals(request.id());
        if(adminUser == null){
            throw new CustomException(ErrorCode.NO_ADMIN_FOUND);
        }

        Long departmentCodeId = request.departmentCodeId();
        Long jobGradeCodeId = request.jobGradeCodeId();
        Long authGroupCodeId = request.authGroupCodeId();

        //현재 데이터와 부서,직급,권한이 다를 경우 부서,직급,권한 그룹이 공통코드 데이터에 있는지 확인
        if(
            !departmentCodeId.equals(adminUser.getDepartmentCodeId()) ||
            !jobGradeCodeId.equals(adminUser.getJobGradeCodeId()) ||
            !authGroupCodeId.equals(adminUser.getAuthGroupCodeId())
        ){
            AdminValidationCodeDto adminValidationCodes = adminCodeValidate(
                    request.departmentCodeId(), request.jobGradeCodeId(), request.authGroupCodeId()
            );

            departmentCodeId = adminValidationCodes.getDepartmentDetailCode().getId();
            jobGradeCodeId = adminValidationCodes.getJobGradeDetailCode().getId();
            authGroupCodeId = adminValidationCodes.getAuthGroupDetailCode().getId();
        }

        //세부 권한들이 공통코드 데이터에 있고, 세부 권한 그룹코드 안에 속해 있는지 확인
        List<Long> requestDetailAuthIds = request.detailAuthCodeIds() == null
                ? List.of()
                : request.detailAuthCodeIds();

        Set<Long> requestedDetailAuthSet = new HashSet<>(requestDetailAuthIds);

        List<Long> existingDetailAuthIds = adminUserAuthRepository
                .findByAdminUserId(adminUser.getId())
                .stream()
                .map(AdminUserAuth::getAdminAuthCodeId)
                .toList();

        Set<Long> existingDetailAuthSet = new HashSet<>(existingDetailAuthIds);

        boolean detailAuthChanged = !requestedDetailAuthSet.equals(existingDetailAuthSet);

        if(detailAuthChanged){
            CommonGroupCode detailAuthGroup = commonGroupCodeRepository
                    .findByGroupCodeIdEquals(CommonCodeUtils.DETAIL_AUTH_GROUP_CODE);
            if(detailAuthGroup == null){
                throw new CustomException(ErrorCode.NO_GROUP_CODE_SEARCHED);
            }

            Map<Long, CommonDetailCode> detailAuthCodes =
                    commonDetailCodeRepository.findAllById(requestDetailAuthIds).stream()
                            .collect(Collectors.toMap(CommonDetailCode::getId, Function.identity()));

            if (detailAuthCodes.size() != requestDetailAuthIds.size()
                    || detailAuthCodes.values().stream().anyMatch(code ->
                    !code.getCommonGroupCodeId().equals(detailAuthGroup.getId()))) {
                throw new CustomException(ErrorCode.NO_DETAIL_AUTH_CODE_SEARCHED);
            }

            //세부 권한 리스트 수정
            adminUserAuthRepository.deleteByAdminUserId(adminUser.getId());
            adminUserAuthRepository.saveAll(
                    requestDetailAuthIds.stream()
                            .map(id -> new AdminUserAuth(adminUser.getId(), id))
                            .toList()
            );
        }

        //관리자 정보 수정
        adminUser.update(
                request.useYn(),
                departmentCodeId,
                jobGradeCodeId,
                authGroupCodeId
        );
        return adminUser;
    }

    @Override
    public AdminUserDetailResponseDto getAdminUserDetail(Long id) {
        AdminUser adminUser = adminUserRepository.findByIdEquals(id);
        if(adminUser == null){
            throw new CustomException(ErrorCode.NO_ADMIN_FOUND);
        }

        List<Long> detailAuthCodeIds = adminUserAuthRepository.findAuthCodeIdsByAdminUserId(id);
        return AdminUserDetailResponseDto.from(adminUser, detailAuthCodeIds);
    }

    @Override
    public PageResponse<AdminUserListResponseDto> getAdminUserList(String keyword, Pageable pageable) {
        return PageResponse.of(adminUserRepository.searchAdminUserList(keyword, pageable));
    }

    @Override
    public UserNumberDuplicateCheckResponseDto checkDuplicateUserNumber(String userNumber) {
        Long count = adminUserRepository.countByUserNumberEquals(userNumber);
        return UserNumberDuplicateCheckResponseDto.from(count);
    }
}