package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.GroupCodeListResponseDto;
import com.example.companyadmin.domain.system.repository.CommonGroupCodeRepository;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SystemServiceImpl extends EgovAbstractServiceImpl implements SystemService {
    private final CommonGroupCodeRepository commonGroupCodeRepository;

    @Override
    public List<GroupCodeListResponseDto> getGroupCodeList(String keyword) {
        return commonGroupCodeRepository.searchGroupCodes(keyword)
                .stream()
                .map(GroupCodeListResponseDto::from) // 엔티티 리스트를 DTO 리스트로 변환
                .toList();
    }
}
