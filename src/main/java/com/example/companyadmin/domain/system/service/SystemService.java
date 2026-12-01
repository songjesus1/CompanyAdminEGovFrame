package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.CreateDetailCodeRequestDto;
import com.example.companyadmin.domain.system.dto.CreateGroupCodeRequestDto;
import com.example.companyadmin.domain.system.dto.DetailCodeListResponseDto;
import com.example.companyadmin.domain.system.dto.GroupCodeListResponseDto;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;

import java.util.List;

public interface SystemService {
    List<GroupCodeListResponseDto> getGroupCodeList(String keyword);

    List<DetailCodeListResponseDto> getDetailCodeList(Long commonGroupCodeId);

    CommonGroupCode createGroupCode(CreateGroupCodeRequestDto request);

    CommonDetailCode createDetailCode(CreateDetailCodeRequestDto request);
}
