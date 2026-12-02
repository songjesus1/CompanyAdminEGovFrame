package com.example.companyadmin.domain.system.controller;

import com.example.companyadmin.domain.system.dto.commoncode.*;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import com.example.companyadmin.domain.system.service.SystemCommonCodeApiService;
import com.example.companyadmin.global.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "시스템/공통코드 관리 (system/codes)", description = "공통 그룹코드, 공통 상세코드 관리")
@RestController
@RequestMapping("/api/system/codes")
@RequiredArgsConstructor
public class SystemCommonCodeApiController {
    private final SystemCommonCodeApiService systemCommonCodeApiService;

    @Operation(
            summary = "그룹코드 생성 api",
            description = "그룹코드 id, 그룹코드명, 설명을 입력하여 그룹코드를 생성합니다."
    )
    @PostMapping("/create-group-code")
    public ResponseEntity<ApiResponse<CommonGroupCode>> createGroupCode(
            @Valid @RequestBody CreateGroupCodeRequestDto request
    ){
        CommonGroupCode commonGroupCode = systemCommonCodeApiService.createGroupCode(request);
        return ResponseEntity.ok(ApiResponse.ok(commonGroupCode));
    }

    @Operation(
            summary = "그룹코드 리스트 가져오는 api",
            description = "그룹코드 리스트를 그룹코드 또는 그룹코드명 기준으로 like 조건으로 가져옵니다."
    )
    @GetMapping("/group-code-list")
    public ResponseEntity<ApiResponse<List<GroupCodeListResponseDto>>> getGroupCodeList(
            @Schema(description = "검색 키워드", example = "검색어")
            String keyword
    ){
        List<GroupCodeListResponseDto> groupCodeList = systemCommonCodeApiService.getGroupCodeList(keyword);
        return ResponseEntity.ok(ApiResponse.ok(groupCodeList));
    }

    @Operation(
            summary = "상세코드 생성 api",
            description = "특정 그룹코드 하위에 새로운 상세코드를 등록합니다."
    )
    @PostMapping("/create-detail-code")
    public ResponseEntity<ApiResponse<CommonDetailCode>> createDetailCode(
            @Valid @RequestBody CreateDetailCodeRequestDto request
    ){
        CommonDetailCode commonDetailCode = systemCommonCodeApiService.createDetailCode(request);
        return ResponseEntity.ok(ApiResponse.ok(commonDetailCode));
    }

    @Operation(
            summary = "상세코드 수정 api",
            description = "입력한 id에 맞는 상세코드를 수정합니다."
    )
    @PatchMapping("/update-detail-code")
    public ResponseEntity<ApiResponse<CommonDetailCode>> updateDetailCode(
            @Valid @RequestBody UpdateDetailCodeRequestDto request
    ){
        CommonDetailCode commonDetailCode = systemCommonCodeApiService.updateDetailCode(request);
        return ResponseEntity.ok(ApiResponse.ok(commonDetailCode));
    }

    @Operation(
            summary = "상세코드 삭제 api",
            description = "입력한 id에 맞는 상세코드를 삭제합니다."
    )
    @DeleteMapping("/delete-detail-code/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDetailCode(
            @PathVariable("id")
            @Parameter(description = "상세코드 id", example = "1")
            @Min(value = 1, message = "상세코드 id는 1 이상이어야 합니다.")
            Long id
    ){
        systemCommonCodeApiService.deleteDetailCode(id);
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @Operation(
            summary = "상세코드 상세정보 api",
            description = "입력한 id에 맞는 상세코드의 상세정보를 가져옵니다."
    )
    @GetMapping("/detail-code-info")
    public ResponseEntity<ApiResponse<DetailCodeInfoResponseDto>> getDetailCodeInfo(
            @Schema(description = "상세코드 id", example = "1")
            Long id
    ){
        DetailCodeInfoResponseDto response = systemCommonCodeApiService.getDetailCodeInfo(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "사용중인 그룹코드별 상세코드 리스트 가져오는 api",
            description = "그룹코드별 상세코드 리스트 중 사용중인 상세코드들만 가져옵니다. 여러 그룹코드별 상세코드를 한번에 가져올 수 있습니다."
    )
    @GetMapping("/using-detail-code-list")
    public ResponseEntity<ApiResponse<Map<String,List<DetailCodeListResponseDto>>>> getUsingDetailCodeList(
            @Schema(description = "문자열로 된 그룹코드 id들을 콤마로 구분해서 가져옵니다.", example = "AUTH_GRP,DEPT_CD")
            @RequestParam
            List<String> groupCodeIds
    ){
        Map<String,List<DetailCodeListResponseDto>> response = systemCommonCodeApiService.getUsingDetailCodeList(groupCodeIds);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "그룹코드별 상세코드 리스트 가져오는 api",
            description = "그룹코드별 상세코드 리스트를 가져옵니다."
    )
    @GetMapping("/detail-code-list")
    public ResponseEntity<ApiResponse<List<DetailCodeListResponseDto>>> getDetailCodeList(
            @Schema(description = "그룹코드 id", example = "1")
            Long commonGroupCodeId
    ){
        List<DetailCodeListResponseDto> detailCodeList = systemCommonCodeApiService.getDetailCodeList(commonGroupCodeId);
        return ResponseEntity.ok(ApiResponse.ok(detailCodeList));
    }
}
