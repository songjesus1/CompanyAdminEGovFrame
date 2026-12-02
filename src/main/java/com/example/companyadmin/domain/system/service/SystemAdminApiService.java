package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.admin.AdminUserDetailResponseDto;
import com.example.companyadmin.domain.system.dto.admin.AdminUserListResponseDto;
import com.example.companyadmin.domain.system.dto.admin.CreateAdminUserRequestDto;
import com.example.companyadmin.domain.system.dto.admin.UpdateAdminUserRequestDto;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.global.common.PageResponse;
import org.springframework.data.domain.Pageable;

public interface SystemAdminApiService {
    AdminUser createAdminUser(CreateAdminUserRequestDto request);

    AdminUser updateAdminUser(UpdateAdminUserRequestDto request);

    AdminUserDetailResponseDto getAdminUserDetail(Long id);

    PageResponse<AdminUserListResponseDto> getAdminUserList(String keyword, Pageable pageable);
}
