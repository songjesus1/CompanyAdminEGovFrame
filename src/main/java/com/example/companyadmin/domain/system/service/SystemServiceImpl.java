package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.CreateDetailCodeRequestDto;
import com.example.companyadmin.domain.system.dto.CreateGroupCodeRequestDto;
import com.example.companyadmin.domain.system.dto.DetailCodeListResponseDto;
import com.example.companyadmin.domain.system.dto.GroupCodeListResponseDto;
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

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SystemServiceImpl extends EgovAbstractServiceImpl implements SystemService {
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
    public List<DetailCodeListResponseDto> getDetailCodeList(Long commonGroupCodeId) {
        return commonDetailCodeRepository.findByCommonGroupCodeIdEqualsOrderBySort(commonGroupCodeId)
                .stream()
                .map(DetailCodeListResponseDto::from)
                .toList();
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
}
