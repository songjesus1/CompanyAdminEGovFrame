package com.example.companyadmin.domain.common.controller;

import com.example.companyadmin.domain.common.dto.AdminUserInfoResponseDto;
import com.example.companyadmin.domain.common.dto.DashBoardProposalListResponseDto;
import com.example.companyadmin.domain.common.dto.DashBoardStatResponseDto;
import com.example.companyadmin.domain.common.service.CommonService;
import com.example.companyadmin.domain.system.dto.commoncode.DetailCodeListResponseDto;
import com.example.companyadmin.global.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Tag(name = "공통 api (common)", description = "모든 페이지에 공통으로 쓰이는 api 또는 대시보드 api")
@RestController
@RequestMapping("/api/common")
@RequiredArgsConstructor
public class CommonApiController {
    private final CommonService commonService;

    @Operation(
            summary = "사용중인 그룹코드별 상세코드 리스트 가져오는 api",
            description = "그룹코드별 상세코드 리스트 중 사용중인 상세코드들만 가져옵니다. 여러 그룹코드별 상세코드를 한번에 가져올 수 있습니다."
    )
    @GetMapping("/using-detail-code-list")
    public ResponseEntity<ApiResponse<Map<String, List<DetailCodeListResponseDto>>>> getUsingDetailCodeList(
            @Schema(description = "문자열로 된 그룹코드 id들을 콤마로 구분해서 가져옵니다.", example = "AUTH_GRP,DEPT_CD")
            @RequestParam
            List<String> groupCodeIds
    ){
        Map<String,List<DetailCodeListResponseDto>> response = commonService.getUsingDetailCodeList(groupCodeIds);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "사원 보유 메뉴 목록 api",
            description = "사원이 보유한 권한에 따라 사이드바의 메뉴 리스트를 가져옵니다."
    )
    @GetMapping("/menu-list")
    public ResponseEntity<ApiResponse<List<String>>> getAdminMenuList(
            HttpServletRequest request
    ){
        List<String> response = commonService.findAdminMenuList(request);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "사원 정보 api",
            description = "현재 로그인한 사용자의 정보를 가져옵니다."
    )
    @GetMapping("/user-info")
    public ResponseEntity<ApiResponse<AdminUserInfoResponseDto>> getAdminUserInfo(
            HttpServletRequest request
    ){
        AdminUserInfoResponseDto response = commonService.getAdminUserInfo(request);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "대시보드 통계 api",
            description = "결재 대기 문서 수, 진행 중인 내 기안 수, 보유 자산 수, 수리/반납 예정 자산 수를 가져옵니다."
    )
    @GetMapping("/dashboard-stat")
    public ResponseEntity<ApiResponse<DashBoardStatResponseDto>> getDashBoardStat(
            HttpServletRequest request
    ){
        DashBoardStatResponseDto response = commonService.getDashBoardStatus(request);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "대시보드-최근 결재 진행 현황 api",
            description = "대시보드에서 최근 결재 진행 현황 중 최근 5개 리스트를 가져옵니다."
    )
    @GetMapping("/dashboard-recent-proposal-list")
    public ResponseEntity<ApiResponse<List<DashBoardProposalListResponseDto>>> getDashBoardProposalList(

    ){
        List<DashBoardProposalListResponseDto> response = commonService.getDashBoardProposalList();
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
