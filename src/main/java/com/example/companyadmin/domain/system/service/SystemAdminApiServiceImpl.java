package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.admin.CreateAdminUserRequestDto;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.domain.system.repository.CommonDetailCodeRepository;
import com.example.companyadmin.domain.system.repository.CommonGroupCodeRepository;
import com.example.companyadmin.global.common.CommonCodeUtils;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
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
    private final CommonGroupCodeRepository commonGroupCodeRepository;
    private final CommonDetailCodeRepository commonDetailCodeRepository;

    @Override
    public AdminUser createAdminUser(CreateAdminUserRequestDto request) {
        //부서,직급,권한 그룹이 공통코드 데이터에 있는지 확인한다.
        List<Long> detailCodeIds = List.of(
                request.departmentCodeId(),
                request.jobGradeCodeId(),
                request.authGroupCodeId()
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
                detailCodeMap.get(request.departmentCodeId()),
                groupCodeMap.get(CommonCodeUtils.DEPARTMENT_GROUP_CODE),
                ErrorCode.NO_DEPARTMENT_CODE_SEARCHED
        );

        //직급코드
        CommonDetailCode jobGradeDetailCode = CommonCodeUtils.validateCode(
                detailCodeMap.get(request.jobGradeCodeId()),
                groupCodeMap.get(CommonCodeUtils.JOB_GRADE_GROUP_CODE),
                ErrorCode.NO_JOB_GRADE_CODE_SEARCHED
        );

        //권한 그룹 코드
        CommonDetailCode authGroupDetailCode = CommonCodeUtils.validateCode(
                detailCodeMap.get(request.authGroupCodeId()),
                groupCodeMap.get(CommonCodeUtils.AUTH_GROUP_GROUP_CODE),
                ErrorCode.NO_AUTH_GROUP_CODE_SEARCHED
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
                departmentDetailCode.getId(),
                jobGradeDetailCode.getId(),
                authGroupDetailCode.getId()
        );
        return adminUserRepository.save(adminUser);
    }
}
