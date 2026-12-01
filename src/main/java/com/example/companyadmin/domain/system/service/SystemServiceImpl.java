package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.CreateGroupCodeRequestDto;
import com.example.companyadmin.domain.system.dto.DetailCodeListResponseDto;
import com.example.companyadmin.domain.system.dto.GroupCodeListResponseDto;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import com.example.companyadmin.domain.system.repository.CommonDetailCodeRepository;
import com.example.companyadmin.domain.system.repository.CommonGroupCodeRepository;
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
}
