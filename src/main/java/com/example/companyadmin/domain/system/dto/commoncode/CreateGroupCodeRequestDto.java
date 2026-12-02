package com.example.companyadmin.domain.system.dto.commoncode;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "그룹코드 추가 요청 DTO")
public record CreateGroupCodeRequestDto (
    @Schema(description = "그룹코드 코드번호", example = "DEPT_CD")
    @NotBlank(message = "코드번호는 필수입니다.")
    @Size(max = 30, message = "코드번호는 30자 이내로 입력해주세요.")
    String groupCodeId,

    @Schema(description = "그룹코드 이름", example = "부서코드")
    @NotBlank(message = "코드 이름은 필수입니다.")
    @Size(max = 30, message = "코드 이름은 30자 이내로 입력해주세요.")
    String groupCodeName,

    @Schema(description = "그룹코드 설명", example = "설명")
    String comment
){
}
