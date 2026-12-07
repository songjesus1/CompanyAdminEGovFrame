package com.example.companyadmin.domain.asset.controller;

import com.example.companyadmin.domain.approval.dto.approvalhistory.ApprovalHistoryRequestDto;
import com.example.companyadmin.domain.asset.dto.*;
import com.example.companyadmin.domain.asset.entity.Asset;
import com.example.companyadmin.domain.asset.service.AssetManagerService;
import com.example.companyadmin.global.common.ApiResponse;
import com.example.companyadmin.global.common.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @Operation(
            summary = "자산 정보 수정 api",
            description = "자산 정보를 수정합니다."
    )
    @PatchMapping("/update-asset")
    public ResponseEntity<ApiResponse<Asset>> updateAsset(
            @Valid @RequestBody UpdateAssetRequestDto request
    ){
        Asset asset = assetManagerService.updateAsset(request);
        return ResponseEntity.ok(ApiResponse.ok(asset));
    }

    @Operation(
            summary = "자산 상태 수정 api",
            description = "선택한 id들 중 사용중이 아닌 자산들의 상태를 수정합니다."
    )
    @PatchMapping("/update-asset-status")
    public ResponseEntity<ApiResponse<Void>> updateAssetStatus(
            @Valid @RequestBody UpdateAssetStatusRequestDto request
    ){
        assetManagerService.updateAssetStatus(request);
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @Operation(
            summary = "자산 삭제 api",
            description = "입력한 id의 자산을 삭제합니다."
    )
    @DeleteMapping("/delete-asset/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAsset(
            @PathVariable("id")
            @Parameter(description = "자산 id", example = "1")
            @Min(value = 1, message = "자산 id는 1 이상이어야 합니다.")
            Long id
    ){
        assetManagerService.deleteAsset(id);
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @Operation(
            summary = "전체 자산 목록 api",
            description = "전체 자산 목록을 조회합니다."
    )
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<PageResponse<AssetListResponseDto>>> getRetentionAssetList(
            @ParameterObject AssetListRequestDto request,
            @ParameterObject @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ){
        PageResponse<AssetListResponseDto> response = assetManagerService.getAssetList(request, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "자산 상세 정보 조회 api",
            description = "자산 상세 정보를 조회합니다."
    )
    @GetMapping("/detail")
    public ResponseEntity<ApiResponse<AssetDetailResponseDto>> getAssetDetail(
            @Schema(description = "자산 id", example = "1")
            Long id
    ){
        AssetDetailResponseDto response = assetManagerService.getAssetDetail(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "담당자 목록 조회 api",
            description = "담당자 목록을 조회합니다.(관리자 목록이랑 비슷한 맥락입니다.)"
    )
    @GetMapping("/manager-admin-list")
    public ResponseEntity<ApiResponse<List<AssetManagerAdminSearchListResponseDto>>> getAssetManagerAdminList(
            @Schema(description = "검색어(담당자 이름)", example = "홍길동")
            String keyword
    ){
        List<AssetManagerAdminSearchListResponseDto> response = assetManagerService.getAssetManagerAdminList(keyword);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
