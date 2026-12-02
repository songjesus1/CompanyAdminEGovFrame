package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.commoncode.*;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;

import java.util.List;

public interface SystemCommonCodeApiService {
    List<GroupCodeListResponseDto> getGroupCodeList(String keyword);

    List<DetailCodeListResponseDto> getDetailCodeList(Long commonGroupCodeId);

    CommonGroupCode createGroupCode(CreateGroupCodeRequestDto request);

    CommonDetailCode createDetailCode(CreateDetailCodeRequestDto request);

    CommonDetailCode updateDetailCode(UpdateDetailCodeRequestDto request);

    void deleteDetailCode(Long id);
}
