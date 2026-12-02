package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.commoncode.*;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;

import java.util.List;
import java.util.Map;

public interface SystemCommonCodeApiService {
    List<GroupCodeListResponseDto> getGroupCodeList(String keyword);

    Map<String,List<DetailCodeListResponseDto>> getUsingDetailCodeList(List<String> groupCodeIds);

    List<DetailCodeListResponseDto> getDetailCodeList(Long commonGroupCodeId);

    DetailCodeInfoResponseDto getDetailCodeInfo(Long id);

    CommonGroupCode createGroupCode(CreateGroupCodeRequestDto request);

    CommonDetailCode createDetailCode(CreateDetailCodeRequestDto request);

    CommonDetailCode updateDetailCode(UpdateDetailCodeRequestDto request);

    void deleteDetailCode(Long id);
}
