package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.DetailCodeListResponseDto;
import com.example.companyadmin.domain.system.dto.GroupCodeListResponseDto;

import java.util.List;

public interface SystemService {
    List<GroupCodeListResponseDto> getGroupCodeList(String keyword);

    List<DetailCodeListResponseDto> getDetailCodeList(Long commonGroupCodeId);
}
