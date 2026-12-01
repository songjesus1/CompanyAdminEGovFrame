package com.example.companyadmin.domain.system.dto;

import com.example.companyadmin.domain.system.entity.CommonDetailCode;
import com.example.companyadmin.domain.system.entity.CommonGroupCode;
import io.swagger.v3.oas.annotations.media.Schema;

import static com.example.companyadmin.global.common.Utils.getUseYnResponse;

@Schema(description = "상세코드 리스트 응답 DTO")
public record DetailCodeListResponseDto(
    @Schema(description = "상세코드 id", example = "1")
    Long id,
    @Schema(description = "상세코드 코드번호", example = "GEN_USR")
    String detailCodeId,
    @Schema(description = "코드명", example = "일반사용자")
    String detailCodeName,
    @Schema(description = "정렬순서", example = "1")
    Long sort,
    @Schema(description = "사용여부", example = "사용")
    String useYn
) {
    public static DetailCodeListResponseDto from(CommonDetailCode entity) {
        return new DetailCodeListResponseDto(
                entity.getId(),
                entity.getDetailCodeId(),
                entity.getDetailCodeName(),
                entity.getSort(),
                getUseYnResponse(entity.getUseYn())
        );
    }
}
