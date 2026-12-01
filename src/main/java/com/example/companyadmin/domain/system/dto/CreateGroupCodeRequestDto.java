package com.example.companyadmin.domain.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "그룹코드 추가 요청 DTO")
public record CreateGroupCodeRequestDto (
    @Schema(description = "그룹코드 코드번호", example = "DEPT_CD")
    String groupCodeId,
    @Schema(description = "그룹코드 이름", example = "부서코드")
    String groupCodeName,
    @Schema(description = "그룹코드 설명", example = "설명")
    String comment
){
}
