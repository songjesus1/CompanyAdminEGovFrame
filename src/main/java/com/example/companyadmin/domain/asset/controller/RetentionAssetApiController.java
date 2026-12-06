package com.example.companyadmin.domain.asset.controller;

import com.example.companyadmin.domain.asset.dto.RetentionAssetListResponseDto;
import com.example.companyadmin.domain.asset.dto.RetentionAssetStatResponseDto;
import com.example.companyadmin.domain.asset.service.RetentionAssetService;
import com.example.companyadmin.global.common.ApiResponse;
import com.example.companyadmin.global.common.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "내 보유 자산 (asset/retention)", description = "내 보유 자산 관련 API")
@RestController
@RequestMapping("/api/asset/retention")
@RequiredArgsConstructor
public class RetentionAssetApiController {
    private final RetentionAssetService retentionAssetService;

    @Operation(
            summary = "내 보유 자산 통계 api",
            description = "내 보유 자산 중 총 보유 자산과 최근 지급일을 조회합니다."
    )
    @GetMapping("/stat")
    public ResponseEntity<ApiResponse<RetentionAssetStatResponseDto>> getRetentionAssetStat(
           HttpServletRequest servletRequest
    ){
        RetentionAssetStatResponseDto response = retentionAssetService.getRetentionAssetStat(servletRequest);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "내 보유 자산 목록 api",
            description = "내 보유 자산 목록을 조회합니다."
    )
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<PageResponse<RetentionAssetListResponseDto>>> getRetentionAssetList(
            HttpServletRequest servletRequest,
            @ParameterObject @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ){
        PageResponse<RetentionAssetListResponseDto> response = retentionAssetService.getRetentionAssetList(
                servletRequest, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
