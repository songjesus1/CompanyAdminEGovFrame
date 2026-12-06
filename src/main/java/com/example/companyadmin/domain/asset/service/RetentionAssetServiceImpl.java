package com.example.companyadmin.domain.asset.service;

import com.example.companyadmin.domain.asset.dto.RetentionAssetListResponseDto;
import com.example.companyadmin.domain.asset.dto.RetentionAssetStatResponseDto;
import com.example.companyadmin.domain.asset.repository.AdminUserAssetRepository;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.repository.AdminUserRepository;
import com.example.companyadmin.global.common.PageResponse;
import com.example.companyadmin.global.config.security.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class RetentionAssetServiceImpl extends EgovAbstractServiceImpl implements RetentionAssetService {
    private final JwtTokenProvider jwtTokenProvider;

    private final AdminUserRepository adminUserRepository;
    private final AdminUserAssetRepository adminUserAssetRepository;

    @Override
    public RetentionAssetStatResponseDto getRetentionAssetStat(HttpServletRequest servletRequest) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(servletRequest, adminUserRepository);
        return adminUserAssetRepository.getRetentionAssetStat(adminUser.getId());
    }

    @Override
    public PageResponse<RetentionAssetListResponseDto> getRetentionAssetList(HttpServletRequest servletRequest, Pageable pageable) {
        AdminUser adminUser = jwtTokenProvider.getAdminUserFromAccessToken(servletRequest, adminUserRepository);
        return PageResponse.of(adminUserAssetRepository.getRetentionAssetList(adminUser.getId(), pageable));
    }
}
