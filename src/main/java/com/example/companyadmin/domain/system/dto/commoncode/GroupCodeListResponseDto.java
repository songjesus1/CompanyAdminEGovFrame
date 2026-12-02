package com.example.companyadmin.domain.system.dto.commoncode;

import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "그룹코드 리스트 응답 DTO")
public record GroupCodeListResponseDto (
    @Schema(description = "그룹코드 id", example = "1")
    Long id,
    @Schema(description = "그룹코드 코드번호", example = "DEPT_CD")
    String groupCodeId,
    @Schema(description = "그룹코드 이름", example = "부서코드")
    String groupCodeName
){
    public static GroupCodeListResponseDto from(CommonGroupCode entity) {
        return new GroupCodeListResponseDto(
                entity.getId(),
                entity.getGroupCodeId(),
                entity.getGroupCodeName()
        );
    }
}
