package com.example.companyadmin.domain.system.controller;

import com.example.companyadmin.domain.system.dto.admin.*;
import com.example.companyadmin.domain.system.entity.AdminUser;
import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.service.SystemAdminApiService;
import com.example.companyadmin.global.common.ApiResponse;
import com.example.companyadmin.global.common.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "시스템/사원 및 권한 관리 (system/users)", description = "사원 정보 및 권한 관리")
@RestController
@RequestMapping("/api/system/users")
@RequiredArgsConstructor
public class SystemAdminApiController {
    private final SystemAdminApiService systemAdminApiService;

    @Operation(
            summary = "사원 상세정보 api",
            description = "사원의 상세정보를 조회합니다."
    )
    @GetMapping("/get-admin-detail")
    public ResponseEntity<ApiResponse<AdminUserDetailResponseDto>> getAdminUserDetail(
            @Schema(description = "사원 id", example = "1")
            Long id
    ){
        AdminUserDetailResponseDto response = systemAdminApiService.getAdminUserDetail(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "사원 리스트 조회 api",
            description = "사원 목록을 조회합니다."
    )
    @GetMapping("/get-admin-list")
    public ResponseEntity<ApiResponse<PageResponse<AdminUserListResponseDto>>> getAdminUserList(
            @Parameter(description = "검색어 (사번 또는 이름)", example = "홍길동")
            @RequestParam(required = false) String keyword,

            @ParameterObject
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ){
        PageResponse<AdminUserListResponseDto> response = systemAdminApiService.getAdminUserList(keyword, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "사원 생성 api",
            description = "새로운 사원을 생성합니다."
    )
    @PostMapping("/create-admin-user")
    public ResponseEntity<ApiResponse<AdminUser>> createAdminUser(
            @Valid @RequestBody CreateAdminUserRequestDto request
    ){
        AdminUser adminUser = systemAdminApiService.createAdminUser(request);
        return ResponseEntity.ok(ApiResponse.ok(adminUser));
    }

    @Operation(
            summary = "사원 수정 api",
            description = "사원 정보를 수정합니다."
    )
    @PatchMapping("/update-admin-user")
    public ResponseEntity<ApiResponse<AdminUser>> updateAdminUser(
            @Valid @RequestBody UpdateAdminUserRequestDto request
    ){
        AdminUser adminUser = systemAdminApiService.updateAdminUser(request);
        return ResponseEntity.ok(ApiResponse.ok(adminUser));
    }

    @Operation(
            summary = "사번 중복체크 api",
            description = "입력한 사번이 중복됐는지 확인합니다."
    )
    @GetMapping("/user-number-check")
    public ResponseEntity<ApiResponse<UserNumberDuplicateCheckResponseDto>> checkDuplicateUserNumber(
            @Schema(description = "사번", example = "1")
            String userNumber
    ){
        UserNumberDuplicateCheckResponseDto response = systemAdminApiService.checkDuplicateUserNumber(userNumber);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
