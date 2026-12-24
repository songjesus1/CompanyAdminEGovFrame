package com.example.companyadmin.domain.common.service;

import com.example.companyadmin.domain.common.dto.AdminUserInfoResponseDto;
import com.example.companyadmin.domain.common.dto.DashBoardProposalListResponseDto;
import com.example.companyadmin.domain.common.dto.DashBoardStatResponseDto;
import com.example.companyadmin.domain.system.dto.commoncode.DetailCodeListResponseDto;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;

public interface CommonService {
    Map<String, List<DetailCodeListResponseDto>> getUsingDetailCodeList(List<String> groupCodeIds);

    List<String> findAdminMenuList(HttpServletRequest request);

    DashBoardStatResponseDto getDashBoardStatus(HttpServletRequest request);

    List<DashBoardProposalListResponseDto> getDashBoardProposalList();

    AdminUserInfoResponseDto getAdminUserInfo(HttpServletRequest request);
}
