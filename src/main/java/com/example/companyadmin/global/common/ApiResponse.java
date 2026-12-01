package com.example.companyadmin.global.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Schema(description = "공통 api 응답")
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiResponse<T> {

    @Schema(description = "성공 여부", example = "true")
    private final boolean success;
    @Schema(description = "성공 또는 에러코드", example = "SUCCESS")
    private final String code;
    @Schema(description = "성공 또는 오류 시의 메시지", example = "요청이 정상적으로 처리되었습니다.")
    private final String message;

    @Schema(description = "api 응답 데이터")
    @JsonInclude(JsonInclude.Include.NON_NULL) // data가 null이면 JSON 응답에서 제외
    private final T data;

    // 성공 응답 (데이터 포함)
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, "SUCCESS", "요청이 정상적으로 처리되었습니다.", data);
    }

    // 성공 응답 (데이터 + 커스텀 메시지)
    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, "SUCCESS", message, data);
    }

    // 성공 응답 (반환 데이터 없음 - 등록/수정/삭제 등)
    public static ApiResponse<Void> ok() {
        return new ApiResponse<>(true, "SUCCESS", "요청이 정상적으로 처리되었습니다.", null);
    }

    // 실패 응답 (에러 코드 + 메시지)
    public static ApiResponse<Void> fail(String code, String message) {
        return new ApiResponse<>(false, code, message, null);
    }

    // 실패 응답 (유효성 검증 에러 상세 데이터 포함)
    public static <T> ApiResponse<T> fail(String code, String message, T errors) {
        return new ApiResponse<>(false, code, message, errors);
    }
}

