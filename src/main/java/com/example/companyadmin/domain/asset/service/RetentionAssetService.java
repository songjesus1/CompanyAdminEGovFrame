package com.example.companyadmin.domain.asset.service;

import com.example.companyadmin.domain.asset.dto.RetentionAssetStatResponseDto;
import jakarta.servlet.http.HttpServletRequest;

public interface RetentionAssetService {
    RetentionAssetStatResponseDto getRetentionAssetStat(HttpServletRequest servletRequest);
}
