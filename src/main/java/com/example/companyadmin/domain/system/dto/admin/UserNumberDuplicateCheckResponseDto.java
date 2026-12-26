package com.example.companyadmin.domain.system.dto.admin;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "사번 중복체크 응답 DTO")
public record UserNumberDuplicateCheckResponseDto(
        @Schema(description = "중복 여부", example = "false")
        boolean isDuplicate
) {
    public static UserNumberDuplicateCheckResponseDto from(Long count){
        return new UserNumberDuplicateCheckResponseDto(
                count >= 1
        );
    }
}
