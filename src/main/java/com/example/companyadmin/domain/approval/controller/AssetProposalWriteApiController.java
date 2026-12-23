package com.example.companyadmin.domain.approval.controller;

import com.example.companyadmin.domain.approval.dto.assetproposalwrite.CreateAssetProposalRequestDto;
import com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetRequestDto;
import com.example.companyadmin.domain.approval.dto.assetproposalwrite.ProposalWriteAssetResponseDto;
import com.example.companyadmin.domain.approval.entity.Proposal;
import com.example.companyadmin.domain.approval.service.AssetProposalWriteService;
import com.example.companyadmin.global.common.ApiResponse;
import com.example.companyadmin.global.common.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Encoding;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Tag(name = "전자결재/기안문 작성 (approval/proposal-write)", description = "전자결재/기안문 작성 관련 api")
@RestController
@RequestMapping("/api/approval/proposal-write")
@RequiredArgsConstructor
public class AssetProposalWriteApiController {
    private final AssetProposalWriteService assetProposalWriteService;

    @Operation(
            summary = "기안문 등록 api",
            description = """
                새로운 기안문 데이터(`data`)와 첨부파일(`files`)을 함께 등록합니다.
                
                #### [data (JSON) 필드 명세]

                | 필드명 | 타입 | 필수 | 제약조건 / 설명 | 예시 |
                | :--- | :--- | :---: | :--- | :--- |
                | `docTypeCodeId` | Long | O | 문서 종류 상세코드 id (1 이상) | `1` |
                | `title` | String | O | 제목 (최대 100자) | `"문서 제목"` |
                | `assetId` | Long | O | 자산 id (1 이상) | `1` |
                | `targetCompletionDt` | String | O | 희망 처리일 (`yyyy-MM-dd`) | `"2026-12-03"` |
                | `reason` | String | X | 상세 사유 | `"사유 내용"` |
                | `comment` | String | X | 비고 | `"비고 내용"` |
                """,
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(
                            mediaType = MediaType.MULTIPART_FORM_DATA_VALUE,
                            encoding = @Encoding(name = "data", contentType = MediaType.APPLICATION_JSON_VALUE)
                    )
            )
    )
    @PostMapping(value = "/create-proposal", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Proposal>> createProposal(
            HttpServletRequest servletRequest,
            @Valid @RequestPart("data") CreateAssetProposalRequestDto request,
            @RequestPart(value = "files", required = false) List<MultipartFile> files
    ) {
        Proposal response = assetProposalWriteService.createAssetProposal(servletRequest, request, files);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "기안문 대상 자산 검색 API",
            description = "자산 분류(`typeCodeId`)와 검색어(`keyword`)로 기안 대상 자산 목록을 페이징 조회합니다."
    )
    @GetMapping("/search-assets")
    public ResponseEntity<ApiResponse<PageResponse<ProposalWriteAssetResponseDto>>> searchAssetsForProposal(
            @ParameterObject ProposalWriteAssetRequestDto request,
            @ParameterObject @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        PageResponse<ProposalWriteAssetResponseDto> response =
                assetProposalWriteService.searchAssetByProposalWrite(request, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @Operation(
            summary = "기안문 대상 자산 상세 정보 조회 API",
            description = "자산 상세 정보를 조회합니다."
    )
    @GetMapping("/get-asset-detail")
    public ResponseEntity<ApiResponse<ProposalWriteAssetResponseDto>> getAssetDetailByProposalWrite(
            @Schema(description = "자산 id", example = "1")
            Long id
    ) {
        ProposalWriteAssetResponseDto response =
                assetProposalWriteService.getAssetDetailByProposalWrite(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
