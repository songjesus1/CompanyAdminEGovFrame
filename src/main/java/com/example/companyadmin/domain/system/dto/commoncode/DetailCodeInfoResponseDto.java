package com.example.companyadmin.domain.system.dto.commoncode;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "상세코드의 상세정보 응답 DTO")
public record DetailCodeInfoResponseDto(
        @Schema(description = "그룹코드 코드번호", example = "DEPT_CD")
        String groupCodeId,

        @Schema(description = "그룹코드 이름", example = "부서코드")
        String groupCodeName,

        @Schema(description = "상세코드 id", example = "MONITOR")
        String detailCodeId,

        @Schema(description = "코드명", example = "일반사용자")
        String detailCodeName,

        @Schema(description = "정렬순서", example = "1")
        Long sort,

        @Schema(description = "사용여부", example = "Y")
        String useYn,

        @Schema(description = "설명", example = "설명")
        String comment
) {
}
