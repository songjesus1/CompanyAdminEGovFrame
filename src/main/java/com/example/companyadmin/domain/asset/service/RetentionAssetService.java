package com.example.companyadmin.domain.asset.service;

import com.example.companyadmin.domain.asset.dto.RetentionAssetListResponseDto;
import com.example.companyadmin.domain.asset.dto.RetentionAssetStatResponseDto;
import com.example.companyadmin.global.common.PageResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Pageable;

public interface RetentionAssetService {
    RetentionAssetStatResponseDto getRetentionAssetStat(HttpServletRequest servletRequest);

    PageResponse<RetentionAssetListResponseDto> getRetentionAssetList(HttpServletRequest servletRequest, Pageable pageable);
}
