package com.example.companyadmin.domain.system.service;

import com.example.companyadmin.domain.system.dto.admin.AdminUserDetailResponseDto;
import com.example.companyadmin.domain.system.dto.admin.CreateAdminUserRequestDto;
import com.example.companyadmin.domain.system.dto.admin.UpdateAdminUserRequestDto;
import com.example.companyadmin.domain.system.entity.AdminUser;

public interface SystemAdminApiService {
    AdminUser createAdminUser(CreateAdminUserRequestDto request);

    AdminUser updateAdminUser(UpdateAdminUserRequestDto request);

    AdminUserDetailResponseDto getAdminUserDetail(Long id);
}
