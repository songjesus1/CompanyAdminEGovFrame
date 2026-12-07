package com.example.companyadmin.domain.asset.service;

import com.example.companyadmin.domain.asset.dto.*;
import com.example.companyadmin.domain.asset.entity.Asset;
import com.example.companyadmin.global.common.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AssetManagerService {
    Asset createAsset(CreateAssetRequestDto request);

    Asset updateAsset(UpdateAssetRequestDto request);

    void deleteAsset(Long id);

    PageResponse<AssetListResponseDto> getAssetList(AssetListRequestDto request, Pageable pageable);

    AssetDetailResponseDto getAssetDetail(Long id);

    List<AssetManagerAdminSearchListResponseDto> getAssetManagerAdminList(String keyword);

    void updateAssetStatus(UpdateAssetStatusRequestDto request);
}
