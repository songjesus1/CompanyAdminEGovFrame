package com.example.companyadmin.domain.asset.controller;

import com.example.companyadmin.domain.asset.dto.CreateAssetRequestDto;
import com.example.companyadmin.domain.asset.entity.Asset;
import com.example.companyadmin.domain.asset.service.AssetManagerService;
import com.example.companyadmin.global.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "전체 자산 대장 (asset/manager)", description = "전체 자산 대장 관리 API")
@RestController
@RequestMapping("/api/asset/manager")
@RequiredArgsConstructor
public class AssetManagerApiController {
    private final AssetManagerService assetManagerService;

    @Operation(
            summary = "신규 자산 등록 api",
            description = "새로운 자산을 등록합니다."
    )
    @PostMapping("/create-asset")
    public ResponseEntity<ApiResponse<Asset>> createAsset(
            @Valid @RequestBody CreateAssetRequestDto request
    ){
        Asset asset = assetManagerService.createAsset(request);
        return ResponseEntity.ok(ApiResponse.ok(asset));
    }
}
