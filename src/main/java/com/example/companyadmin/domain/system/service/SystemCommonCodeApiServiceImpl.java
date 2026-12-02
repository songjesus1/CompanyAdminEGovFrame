package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.commoncode.*;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import com.example.companyadmin.domain.system.repository.CommonDetailCodeRepository;
import com.example.companyadmin.domain.system.repository.CommonGroupCodeRepository;
import com.example.companyadmin.global.error.CustomException;
import com.example.companyadmin.global.error.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SystemCommonCodeApiServiceImpl extends EgovAbstractServiceImpl implements SystemCommonCodeApiService {
    private final CommonGroupCodeRepository commonGroupCodeRepository;
    private final CommonDetailCodeRepository commonDetailCodeRepository;

    @Override
    public List<GroupCodeListResponseDto> getGroupCodeList(String keyword) {
        return commonGroupCodeRepository.searchGroupCodes(keyword)
                .stream()
                .map(GroupCodeListResponseDto::from)
                .toList();
    }

    @Override
    public Map<String,List<DetailCodeListResponseDto>> getUsingDetailCodeList(List<String> groupCodeIds) {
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
    public List<DetailCodeListResponseDto> getDetailCodeList(Long commonGroupCodeId) {
        return commonDetailCodeRepository.findByCommonGroupCodeIdEqualsOrderBySort(commonGroupCodeId)
                .stream()
                .map(DetailCodeListResponseDto::from)
                .toList();
    }

    @Override
    public DetailCodeInfoResponseDto getDetailCodeInfo(Long id) {
        return commonDetailCodeRepository.searchDetailCodeInfo(id);
    }

    @Override
    public CommonGroupCode createGroupCode(CreateGroupCodeRequestDto request) {
        CommonGroupCode commonGroupCode = new CommonGroupCode(
                request.groupCodeId(),
                request.groupCodeName(),
                request.comment()
        );
        return commonGroupCodeRepository.save(commonGroupCode);
    }

    @Override
    public CommonDetailCode createDetailCode(CreateDetailCodeRequestDto request) {
        //그룹코드가 있는지 먼저 확인
        CommonGroupCode commonGroupCode = commonGroupCodeRepository.findByIdEquals(request.commonGroupCodeId());
        if(commonGroupCode == null){
            throw new CustomException(ErrorCode.NO_GROUP_CODE_SEARCHED);
        }

        //중복 sort가 있을 경우 기존 데이터의 sort를 뒤로 밀기
        if (commonDetailCodeRepository.existsByCommonGroupCodeIdAndSort(request.commonGroupCodeId(), request.sort())) {
            commonDetailCodeRepository.incrementSortFrom(request.commonGroupCodeId(), request.sort());
        }

        // 신규 상세코드 저장
        CommonDetailCode commonDetailCode = new CommonDetailCode(
                request.detailCodeId(),
                request.detailCodeName(),
                request.commonGroupCodeId(),
                request.sort(),
                request.useYn(),
                request.comment()
        );

        return commonDetailCodeRepository.save(commonDetailCode);
    }

    @Override
    public CommonDetailCode updateDetailCode(UpdateDetailCodeRequestDto request) {
        // 수정할 상세코드 존재 여부 확인
        CommonDetailCode detailCode = commonDetailCodeRepository.findByIdEquals(request.id());
        if(detailCode == null){
            throw new CustomException(ErrorCode.NO_GROUP_CODE_SEARCHED);
        }

        Long groupCodeId = detailCode.getCommonGroupCodeId();
        Long oldSort = detailCode.getSort();
        Long newSort = request.sort();

        // 정렬 순서가 변경된 경우에만 다른 항목들의 순서 재정렬
        if (newSort != null && !newSort.equals(oldSort)) {
            if (newSort < oldSort) {
                // 예: 4번 -> 2번으로 이동 (기존 2, 3번을 3, 4번으로 밀기)
                commonDetailCodeRepository.shiftSortDown(groupCodeId, request.id(), newSort, oldSort);
            } else {
                // 예: 2번 -> 4번으로 이동 (기존 3, 4번을 2, 3번으로 당기기)
                commonDetailCodeRepository.shiftSortUp(groupCodeId, request.id(), oldSort, newSort);
            }

            // clearAutomatically = true로 인해 영속성 컨텍스트가 비워졌으므로 엔티티 재조회
            detailCode = commonDetailCodeRepository.findByIdEquals(request.id());
            if(detailCode == null){
                throw new CustomException(ErrorCode.NO_GROUP_CODE_SEARCHED);
            }
        }

        // 엔티티 필드 업데이트 (트랜잭션 종료 시 Dirty Checking으로 자동 UPDATE)
        detailCode.update(
                request.detailCodeName(),
                newSort,
                request.useYn(),
                request.comment()
        );

        return detailCode;
    }

    @Override
    public void deleteDetailCode(Long id) {
        // 삭제할 상세코드 존재 여부 확인
        CommonDetailCode detailCode = commonDetailCodeRepository.findByIdEquals(id);
        if(detailCode == null){
            throw new CustomException(ErrorCode.NO_GROUP_CODE_SEARCHED);
        }

        Long groupCodeId = detailCode.getCommonGroupCodeId();
        Long deletedSort = detailCode.getSort();

        // 상세코드 삭제
        commonDetailCodeRepository.delete(detailCode);

        // 삭제된 순번보다 뒤에 있던 항목들을 앞으로 한 칸씩(-1) 당기기
        if (deletedSort != null) {
            commonDetailCodeRepository.decrementSortAfter(groupCodeId, deletedSort);
        }
    }
}
