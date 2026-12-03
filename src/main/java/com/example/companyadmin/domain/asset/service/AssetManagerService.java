package com.example.companyadmin.domain.asset.service;

import com.example.companyadmin.domain.asset.dto.CreateAssetRequestDto;
import com.example.companyadmin.domain.asset.entity.Asset;

public interface AssetManagerService {
    Asset createAsset(CreateAssetRequestDto request);

    void deleteAsset(Long id);
}
